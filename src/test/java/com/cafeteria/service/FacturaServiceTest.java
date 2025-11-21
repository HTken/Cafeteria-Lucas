package com.cafeteria.service;

import com.cafeteria.model.Factura;
import com.cafeteria.model.Pedido;
import com.cafeteria.model.Producto;
import com.cafeteria.repository.FacturaRepository;
import com.cafeteria.repository.PedidoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FacturaServiceTest {

    @Mock FacturaRepository facturaRepository;
    @Mock PedidoRepository pedidoRepository;
    @InjectMocks FacturaService facturaService;

    @BeforeEach void setUp(){ MockitoAnnotations.openMocks(this); }

    @Test void generarFacturaTest(){
        Producto prod = new Producto(); prod.setPrecio(10.0);
        Pedido pedido = new Pedido(); pedido.setId(1L); pedido.setProductos(List.of(prod));

        when(pedidoRepository.findById(1L)).thenReturn(Optional.of(pedido));
        when(facturaRepository.save(any(Factura.class))).thenAnswer(inv -> inv.getArgument(0));

        Factura f = facturaService.generarFactura(1L);

        assertNotNull(f);
        assertEquals(10.0, f.getTotal());
    }
}
