package com.cafeteria.service;

import com.cafeteria.model.Factura;
import com.cafeteria.model.Pedido;
import com.cafeteria.repository.FacturaRepository;
import com.cafeteria.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class FacturaService {

    private final FacturaRepository repo;
    private final PedidoRepository pedidoRepository;

    public FacturaService(FacturaRepository repo, PedidoRepository pedidoRepository) {
        this.repo = repo;
        this.pedidoRepository = pedidoRepository;
    }

    public Factura save(Factura f){ return repo.save(f); }
    public java.util.List<Factura> findAll(){ return repo.findAll(); }
    public Optional<Factura> findById(Long id){ return repo.findById(id); }
    public void delete(Long id){ repo.deleteById(id); }

    public Factura generarFactura(Long pedidoId){
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        double total = pedido.getProductos() == null ? 0.0 :
                pedido.getProductos().stream().mapToDouble(p -> p.getPrecio() == null ? 0.0 : p.getPrecio()).sum();

        Factura factura = Factura.builder()
                .pedido(pedido)
                .fecha(LocalDateTime.now())
                .total(total)
                .build();

        return repo.save(factura);
    }
}