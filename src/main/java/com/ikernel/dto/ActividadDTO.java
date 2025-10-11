package com.ikernel.dto;

import com.ikernel.entity.*;
import lombok.Data;

import java.util.List;

@Data
public class ActividadDTO {

    private Long idActividad;

    private String nombre;

    private String descripcion;

    private String prioridad;

    private String estado; //esta debe ser en % siendo 0 sin empezar y 100 finalizada

    private EtapaDTO etapa;

    private UsuarioDTO desarrollador;

    private Proyecto proyecto;

    private List<ErrorProyectoDTO> erroresProyectos;

    private List<InterrupcionDTO> interrupciones;
}
