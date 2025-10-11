package com.ikernel.dto;

import com.ikernel.entity.Actividad;
import com.ikernel.entity.Proyecto;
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
