package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.Resultado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultadoRepository extends JpaRepository<Resultado, Long> {
    List<Resultado> findBySolicitudId(Long solicitudId);
}