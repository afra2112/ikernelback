package com.ikernel.repository;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    List<Usuario> findByRolAndHabilitadoTrue(RolesEnum rol);
}
