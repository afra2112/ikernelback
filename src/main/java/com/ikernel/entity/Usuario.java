package com.ikernel.entity;

import com.ikernel.config.enums.RolesEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @Enumerated(EnumType.STRING)
    private RolesEnum rol;

    @ManyToMany
    @JoinTable(
            name = "usuarios_proyectos",
            joinColumns = @JoinColumn(name = "id_usuario"),
            inverseJoinColumns = @JoinColumn(name = "id_proyecto")
    )
    private List<Proyecto> proyectos;
}
