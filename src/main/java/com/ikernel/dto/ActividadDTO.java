package com.ikernel.dto;

import lombok.Data;

@Data
public class ActividadDTO {

    private Long idActividad;

    private String nombre;

    private String descripcion;

    private String prioridad;

    private String estado; //esta debe ser en % siendo 0 sin empezar y 100 finalizada

    private Long idUsuarioDesarrollador;

    private Long idProyecto;
}
