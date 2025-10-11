package com.ikernel.entity;

import com.ikernel.config.enums.UrgenciaActividadEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "actividades")
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idActividad;

    private String nombre;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private UrgenciaActividadEnum prioridad;

    private String estado; //esta debe ser en % siendo 0 sin empezar y 100 finalizada

    @ManyToOne
    @JoinColumn(name = "id_etapa")
    private Etapa etapa;

    @ManyToOne
    @JoinColumn(name = "id_desarrollador")
    private Usuario desarrollador;

    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    private Proyecto proyecto;

    @OneToMany(mappedBy = "actividad")
    private List<ErrorProyecto> erroresProyectos;

    @OneToMany(mappedBy = "actividad")
    private List<Interrupcion> interrupciones;
}
