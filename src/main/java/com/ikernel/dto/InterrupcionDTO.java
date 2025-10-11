package com.ikernel.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class InterrupcionDTO {

    private Long idInterrupcion;

    private String observacion;

    private String duracion;

    private LocalDate fecha;

    private ActividadDTO actividad;
}
