package com.cafeteria.service;

import com.cafeteria.factory.PedidoFactory;
import com.cafeteria.model.Cliente;
import com.cafeteria.model.Pedido;
import com.cafeteria.model.Producto;
import com.cafeteria.repository.ClienteRepository;
import com.cafeteria.repository.PedidoRepository;
import com.cafeteria.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    private PedidoFactory pedidoFactory;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository,
                         ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    // inyectar factory (en controller o test)
    public void setPedidoFactory(PedidoFactory factory){ this.pedidoFactory = factory; }

    public Pedido crearPedido(Long clienteId, List<Long> productosIds){
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Pedido pedido = pedidoFactory.crearPedido();
        pedido.setCliente(cliente);

        for(Long id : productosIds){
            Producto p = productoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            pedido.getProductos().add(p);
        }

        double total = pedido.getProductos().stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> findAll(){ return pedidoRepository.findAll(); }
    public Optional<Pedido> findById(Long id){ return pedidoRepository.findById(id); }
    public Pedido save(Pedido p){ return pedidoRepository.save(p); }
    public void delete(Long id){ pedidoRepository.deleteById(id); }
}