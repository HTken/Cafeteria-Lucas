package com.cafeteria.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
}
