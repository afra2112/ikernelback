package com.ikernel.entity;

import com.ikernel.config.enums.EstadoProyectoEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "proyectos")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProyecto;

    private String nombre;

    private String cliente;

    private String descripcion;

    private String objetivos;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    private EstadoProyectoEnum estado;

    private boolean habilitado = true;

    private String prioridad;

    private Long presupuesto;

    @ManyToOne
    @JoinColumn(name = "id_lider")
    private Usuario lider;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.EAGER)
    private List<Etapa> etapas;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.EAGER)
    private List<Interrupcion> interrupciones;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.EAGER)
    private List<Actividad> actividades;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "proyectos_usuarios",
            joinColumns = @JoinColumn(name = "id_proyecto"),
            inverseJoinColumns = @JoinColumn(name = "id_usuario")
    )
    private List<Usuario> desarrolladores;
}
