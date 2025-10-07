package com.ikernel.dto;

import lombok.Data;

@Data
public class EtapaDTO {

    private Long idEtapa;

    private String nombre;

    private String descripcion;

    private ProyectoDTO proyecto;
}
