package com.ikernel.dto;

import com.ikernel.entity.Actividad;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ProyectoDTO {

    private Long idProyecto;

    private String nombre;

    private String cliente;

    private String descripcion;

    private String objetivos;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private String estado;

    private boolean habilitado = true;

    private String prioridad;

    private Long presupuesto;

    private Long idLider;

    private List<Long> desarrolladoresIds;

    private List<UsuarioDTO> desarrolladores;

    private List<EtapaDTO> etapas;

    private List<ActividadDTO> actividades;
}
