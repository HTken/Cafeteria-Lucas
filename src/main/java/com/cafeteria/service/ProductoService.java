package com.cafeteria.service;

import com.cafeteria.model.Producto;
import com.cafeteria.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    public ProductoService(ProductoRepository repo){ this.repo = repo; }
    public Producto save(Producto p){ return repo.save(p); }
    public List<Producto> findAll(){ return repo.findAll(); }
    public Optional<Producto> findById(Long id){ return repo.findById(id); }
    public void delete(Long id){ repo.deleteById(id); }
    public List<Producto> findAllById(Iterable<Long> ids){ return repo.findAllById(ids); }
}