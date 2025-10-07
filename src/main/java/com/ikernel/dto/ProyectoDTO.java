package com.ikernel.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ProyectoDTO {

    private Long idProyecto;

    private String nombre;

    private String descripcion;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private String estado;

    private boolean habilitado = true;

    private Long idLider;

    private List<Long> desarrolladoresIds;
}
