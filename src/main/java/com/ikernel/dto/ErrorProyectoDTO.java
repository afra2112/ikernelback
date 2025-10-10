package com.ikernel.dto;

import com.ikernel.config.enums.TipoErrorEnum;
import com.ikernel.entity.Usuario;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ErrorProyectoDTO {

    private Long idError;

    private TipoErrorEnum tipoError;

    private String observacion;

    private EtapaDTO etapa;

    private LocalDate fechaDeteccion;

    private String severidad;

    private String estado;

    private Long idDesarrolladorReporta;

}
