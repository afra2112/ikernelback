package com.ikernel.dto;

import com.ikernel.config.enums.TipoErrorEnum;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ErrorProyectoDTO {

    private Long idError;

    private TipoErrorEnum tipoError;

    private String observacion;

    private LocalDate fechaDeteccion;

    private String severidad;

    private String estado;

    private UsuarioDTO desarrolladorReporta;

    private ActividadDTO actividad;
}
