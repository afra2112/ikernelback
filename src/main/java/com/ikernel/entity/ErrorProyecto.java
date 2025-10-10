package com.ikernel.entity;

import com.ikernel.config.enums.TipoErrorEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "errores")
public class ErrorProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idError;

    @Enumerated(EnumType.STRING)
    private TipoErrorEnum tipoError;

    private String observacion;

    private LocalDate fechaDeteccion;

    private String severidad;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario desarrolladorReporta;

    @ManyToMany(mappedBy = "errores")
    private List<Etapa> etapas = new ArrayList<>();
}
