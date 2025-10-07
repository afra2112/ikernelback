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

    private LocalDate nacimiento;

    private String foto;

    private String especialidad;

    private String profesion;

    private String direccion;

    private boolean habilitado = true; //este campo no es el del soft delete si no el de ver si trabaja o no en la empresa

    private String rol;

    private List<Long> proyectosIds;
}
