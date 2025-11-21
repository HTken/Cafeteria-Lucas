package com.cafeteria.controller;

import com.cafeteria.model.Pedido;
import com.cafeteria.service.PedidoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoService pedidoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Pedido pedido1;
    private Pedido pedido2;

    @BeforeEach
    void setUp() {
        pedido1 = new Pedido();
        pedido1.setId(1L);

        pedido2 = new Pedido();
        pedido2.setId(2L);
    }

    @Test
    void testListar() throws Exception {
        List<Pedido> lista = Arrays.asList(pedido1, pedido2);
        when(pedidoService.findAll()).thenReturn(lista);

        mockMvc.perform(get("/api/pedidos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testGetById() throws Exception {
        when(pedidoService.findById(1L)).thenReturn(Optional.of(pedido1));

        mockMvc.perform(get("/api/pedidos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testCrearPedido() throws Exception {
        when(pedidoService.crearPedido(anyLong(), anyList())).thenReturn(pedido1);

        mockMvc.perform(post("/api/pedidos")
                        .param("clienteId", "10")
                        .param("productosIds", "2", "3", "4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testActualizar() throws Exception {
        Pedido actualizado = new Pedido();
        actualizado.setId(1L);

        when(pedidoService.save(any(Pedido.class))).thenReturn(actualizado);

        mockMvc.perform(put("/api/pedidos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(actualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void testEliminar() throws Exception {
        doNothing().when(pedidoService).delete(1L);

        mockMvc.perform(delete("/api/pedidos/1"))
                .andExpect(status().isOk());

        verify(pedidoService, times(1)).delete(1L);
    }
}
