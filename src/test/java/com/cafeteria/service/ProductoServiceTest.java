package com.cafeteria.service;

import com.cafeteria.model.Producto;
import com.cafeteria.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServiceTest {

    @Mock ProductoRepository repo;
    @InjectMocks ProductoService service;

    @BeforeEach void setUp(){ MockitoAnnotations.openMocks(this); }

    @Test void crearProductoTest(){
        Producto p = Producto.builder().nombre("Café").precio(5.0).build();
        when(repo.save(any())).thenReturn(p);
        Producto r = service.save(p);
        assertEquals("Café", r.getNombre());
    }

    @Test void listarTest(){
        when(repo.findAll()).thenReturn(List.of(new Producto(), new Producto()));
        assertEquals(2, service.findAll().size());
    }

    @Test void obtenerPorIdTest(){
        Producto p = new Producto(); p.setId(2L);
        when(repo.findById(2L)).thenReturn(Optional.of(p));
        Optional<Producto> r = service.findById(2L);
        assertTrue(r.isPresent());
    }
}