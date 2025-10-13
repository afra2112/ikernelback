package com.ikernel.dto;

import lombok.Data;

import java.util.List;

@Data
public class EtapaDTO {

    private Long idEtapa;

    private String nombre;

    private String descripcion;

    private String estado; //Pendiente, En proceso, Finalizada

    private Long idProyecto;

    private List<ActividadDTO> actividades;
}
