package com.ikernel.dto;

import com.ikernel.config.enums.TipoErrorEnum;
import lombok.Data;

@Data
public class ErrorDTO {

    private Long idError;

    private TipoErrorEnum tipoError;

    private String observacion;

    private EtapaDTO etapa;
}
