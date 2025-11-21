package com.cafeteria.service;

import com.cafeteria.model.Cliente;
import com.cafeteria.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClienteServiceTest {

    @Mock ClienteRepository repo;
    @InjectMocks ClienteService service;

    @BeforeEach void setUp(){ MockitoAnnotations.openMocks(this); }

    @Test void guardarClienteTest(){
        Cliente c = Cliente.builder().nombre("Juan").email("j@mail").build();
        when(repo.save(any())).thenReturn(c);
        Cliente r = service.save(c);
        assertEquals("Juan", r.getNombre());
        verify(repo).save(c);
    }

    @Test void buscarPorIdTest(){
        Cliente c = new Cliente(); c.setId(1L);
        when(repo.findById(1L)).thenReturn(Optional.of(c));
        Optional<Cliente> r = service.findById(1L);
        assertTrue(r.isPresent());
    }
}