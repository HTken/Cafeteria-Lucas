package com.cafeteria.service;

import com.cafeteria.factory.PedidoConcretoFactory;
import com.cafeteria.model.Cliente;
import com.cafeteria.model.Pedido;
import com.cafeteria.model.Producto;
import com.cafeteria.repository.ClienteRepository;
import com.cafeteria.repository.PedidoRepository;
import com.cafeteria.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PedidoServiceTest {

    @Mock PedidoRepository pedidoRepository;
    @Mock ProductoRepository productoRepository;
    @Mock ClienteRepository clienteRepository;
    @InjectMocks PedidoService pedidoService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
        pedidoService.setPedidoFactory(new PedidoConcretoFactory());
    }

    @Test
    void crearPedidoConFactoryMethodTest(){
        Cliente cliente = new Cliente(); cliente.setId(1L);
        Producto p1 = new Producto(); p1.setId(1L); p1.setPrecio(5.0);

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(productoRepository.findById(1L)).thenReturn(Optional.of(p1));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(inv -> inv.getArgument(0));

        Pedido pedido = pedidoService.crearPedido(1L, List.of(1L));

        assertNotNull(pedido);
        assertEquals(cliente, pedido.getCliente());
        assertEquals(1, pedido.getProductos().size());
        assertEquals(5.0, pedido.getTotal());
    }
}