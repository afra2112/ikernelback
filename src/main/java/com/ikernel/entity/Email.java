package com.ikernel.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "emails")
public class Email {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmail;

    private String nombre;

    private String emailOrigen;

    private String emailDestino;

    private String telefono;

    private String asunto;

    @Column(length = 2000)

    private String mensaje;

    private LocalDateTime fecha;

    private boolean activo = true;
}
