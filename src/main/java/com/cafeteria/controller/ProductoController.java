package com.cafeteria.controller;

import com.cafeteria.model.Producto;
import com.cafeteria.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service){ this.service = service; }

    @GetMapping public List<Producto> listar(){ return service.findAll(); }
    @GetMapping("/{id}") public Producto get(@PathVariable Long id){ return service.findById(id).orElse(null); }
    @PostMapping public Producto crear(@RequestBody Producto p){ return service.save(p); }
    @PutMapping("/{id}") public Producto actualizar(@PathVariable Long id, @RequestBody Producto p){ p.setId(id); return service.save(p); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id){ service.delete(id); }
}