package com.ikernel.repository;

import com.ikernel.entity.Proyecto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProyectoRepository extends JpaRepository<Proyecto,Long> {
    List<Proyecto> findAllByOrderByFechaInicioDesc();
}
