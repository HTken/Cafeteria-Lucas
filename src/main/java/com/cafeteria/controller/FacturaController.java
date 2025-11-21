package com.cafeteria.controller;

import com.cafeteria.model.Factura;
import com.cafeteria.service.FacturaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {
    private final FacturaService service;
    public FacturaController(FacturaService service){ this.service = service; }

    @GetMapping public List<Factura> listar(){ return service.findAll(); }
    @GetMapping("/{id}") public Factura get(@PathVariable Long id){ return service.findById(id).orElse(null); }
    @PostMapping public Factura crear(@RequestParam Long pedidoId){ return service.generarFactura(pedidoId); }
    @PutMapping("/{id}") public Factura actualizar(@PathVariable Long id, @RequestBody Factura f){ f.setId(id); return service.save(f); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id){ service.delete(id); }
}
