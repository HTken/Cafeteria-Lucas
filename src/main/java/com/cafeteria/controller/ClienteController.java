package com.cafeteria.controller;

import com.cafeteria.model.Cliente;
import com.cafeteria.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService service;
    
    
    public ClienteController(ClienteService service){ this.service = service; }

    @GetMapping public List<Cliente> listar(){ return service.findAll(); }
    @GetMapping("/{id}") public Cliente get(@PathVariable Long id){ return service.findById(id).orElse(null); }
    @PostMapping public Cliente crear(@RequestBody Cliente c){ return service.save(c); }
    @PutMapping("/{id}") public Cliente actualizar(@PathVariable Long id, @RequestBody Cliente c){ c.setId(id); return service.save(c); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id){ service.delete(id); }
}