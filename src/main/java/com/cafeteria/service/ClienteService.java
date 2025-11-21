package com.cafeteria.service;

import com.cafeteria.model.Cliente;
import com.cafeteria.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo){ this.repo = repo; }
    public Cliente save(Cliente c){ return repo.save(c); }
    public List<Cliente> findAll(){ return repo.findAll(); }
    public Optional<Cliente> findById(Long id){ return repo.findById(id); }
    public void delete(Long id){ repo.deleteById(id); }
}