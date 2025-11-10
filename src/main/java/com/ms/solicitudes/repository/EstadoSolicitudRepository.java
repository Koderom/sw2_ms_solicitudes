package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.EstadoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoSolicitudRepository extends JpaRepository<EstadoSolicitud, Long> {
}