package com.ikernel.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "etapas")
public class Etapa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtapa;

    private String nombre;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    private Proyecto proyecto;

    @ManyToMany
    @JoinTable(
            name = "etapas_errores",
            joinColumns = @JoinColumn(name = "id_etapa"),
            inverseJoinColumns = @JoinColumn(name = "id_error")
    )
    private List<ErrorProyecto> errores = new ArrayList<>();

}
