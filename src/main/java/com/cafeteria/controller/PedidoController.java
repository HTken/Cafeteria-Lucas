package com.cafeteria.controller;

import com.cafeteria.factory.PedidoConcretoFactory;
import com.cafeteria.model.Pedido;
import com.cafeteria.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
        // inyectar factory por defecto
        this.pedidoService.setPedidoFactory(new PedidoConcretoFactory());
    }

    @GetMapping public List<Pedido> listar(){ return pedidoService.findAll(); }
    @GetMapping("/{id}") public Pedido get(@PathVariable Long id){ return pedidoService.findById(id).orElse(null); }

    @PostMapping
    public Pedido crear(@RequestParam Long clienteId, @RequestParam List<Long> productosIds){
        return pedidoService.crearPedido(clienteId, productosIds);
    }

    @PutMapping("/{id}") public Pedido actualizar(@PathVariable Long id, @RequestBody Pedido p){ p.setId(id); return pedidoService.save(p); }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id){ pedidoService.delete(id); }
}