package com.cafeteria.controller;

import com.cafeteria.model.Cliente;
import com.cafeteria.service.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClienteController.class)
public class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClienteService service;

    @Autowired
    private ObjectMapper objectMapper;

    // 🔹 TEST: Listar clientes
    @Test
    void testListarClientes() throws Exception {
        Mockito.when(service.findAll())
                .thenReturn(Arrays.asList(
                        new Cliente(1L,"Juan","juan@example.com"),
                        new Cliente(2L,"Maria","maria@example.com")
                ));

        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Juan"));
    }

    // 🔹 TEST: Obtener cliente por ID
    @Test
    void testObtenerClientePorId() throws Exception {
        Cliente cli = new Cliente(1L,"Juan","juan@example.com");

        Mockito.when(service.findById(1L)).thenReturn(Optional.of(cli));

        mockMvc.perform(get("/api/clientes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    // 🔹 TEST: Crear cliente
    @Test
    void testCrearCliente() throws Exception {
        Cliente cli = new Cliente(1L,"Nuevo","nuevo@example.com");

        Mockito.when(service.save(Mockito.any(Cliente.class)))
                .thenReturn(cli);

        mockMvc.perform(post("/api/clientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cli)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    // 🔹 TEST: Actualizar cliente
    @Test
    void testActualizarCliente() throws Exception {
        Cliente cli = new Cliente(1L,"Editado","editado@example.com");

        Mockito.when(service.save(Mockito.any(Cliente.class)))
                .thenReturn(cli);

        mockMvc.perform(put("/api/clientes/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cli)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Editado"));
    }

    // 🔹 TEST: Eliminar cliente
    @Test
    void testEliminarCliente() throws Exception {
        mockMvc.perform(delete("/api/clientes/1"))
                .andExpect(status().isOk());
    }
}
