package com.cafeteria.repository;
import com.cafeteria.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
 
public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
