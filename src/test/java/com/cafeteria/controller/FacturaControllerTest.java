package com.cafeteria.controller;

import com.cafeteria.model.Factura;
import com.cafeteria.service.FacturaService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FacturaController.class)
class FacturaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FacturaService facturaService;

    private Factura factura;

    @BeforeEach
    void setUp() {
        factura = new Factura();
        factura.setId(1L);
        factura.setTotal(20.0);
        factura.setFecha(LocalDateTime.now());
    }

    @Test
    void listarTest() throws Exception {

        when(facturaService.findAll()).thenReturn(List.of(factura));

        mockMvc.perform(get("/api/facturas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].total").value(20.0));
    }

    @Test
    void getByIdTest() throws Exception {

        when(facturaService.findById(1L)).thenReturn(Optional.of(factura));

        mockMvc.perform(get("/api/facturas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.total").value(20.0));
    }

    @Test
    void crearFacturaTest() throws Exception {

        when(facturaService.generarFactura(1L)).thenReturn(factura);

        mockMvc.perform(post("/api/facturas")
                .param("pedidoId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.total").value(20.0));
    }

    @Test
    void actualizarTest() throws Exception {

        when(facturaService.save(any(Factura.class))).thenReturn(factura);

        String json = """
        {
            "total": 20.0
        }
        """;

        mockMvc.perform(put("/api/facturas/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.total").value(20.0));
    }

    @Test
    void eliminarTest() throws Exception {

        Mockito.doNothing().when(facturaService).delete(1L);

        mockMvc.perform(delete("/api/facturas/1"))
                .andExpect(status().isOk());

        verify(facturaService, times(1)).delete(1L);
    }
}
