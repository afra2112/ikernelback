package com.ikernel.repository;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.entity.Proyecto;
import com.ikernel.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByRol(RolesEnum rol);
    List<Usuario> findByRolAndHabilitadoTrue(RolesEnum rol);

    @Query("""
            SELECT u FROM Usuario u
            WHERE u.rol = 'DESARROLLADOR'
            AND :proyecto NOT MEMBER OF u.proyectos 
            """)
    List<Usuario> obtenerDesarrolladoresDisponiblesEnProyecto(@Param("proyecto")Proyecto proyecto);
}
