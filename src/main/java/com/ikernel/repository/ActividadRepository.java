package com.ikernel.repository;

import com.ikernel.entity.Actividad;
import com.ikernel.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByDesarrollador(Usuario usuario);
}
