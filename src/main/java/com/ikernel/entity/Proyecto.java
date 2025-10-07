package com.ikernel.entity;

import com.ikernel.config.enums.EstadoProyectoEnum;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "proyectos")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProyecto;

    private String nombre;

    private String descripcion;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    private EstadoProyectoEnum estado;

    private boolean habilitado = true;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario lider;

    @ManyToMany(mappedBy = "proyectos")
    private List<Usuario> desarrolladores;
}
