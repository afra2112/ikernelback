package com.ikernel.repository;

import com.ikernel.entity.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailRepository extends JpaRepository<Email, Long> {
    List<Email> findByEmailDestinoAndActivoOrderByFechaDesc(String emailDestino, boolean activo);
    List<Email> findByEmailOrigenAndActivoOrderByFechaDesc(String emailOrigen, boolean activo);
}
