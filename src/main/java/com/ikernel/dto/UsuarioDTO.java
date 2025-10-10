package com.ikernel.dto;

import com.ikernel.config.enums.RolesEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class UsuarioDTO {

    private Long idUsuario;

    private String nombre;

    private String apellido;

    private String email;

    private String password;

    private String identificacion;

    private LocalDate nacimiento;

    private String foto;

    private String especialidad;

    private String profesion;

    private String direccion;

    private boolean habilitado = true;

    private String rol;

    private List<Long> proyectosIds;
}
