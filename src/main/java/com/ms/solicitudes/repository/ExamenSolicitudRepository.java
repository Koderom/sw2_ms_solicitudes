package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.ExamenSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExamenSolicitudRepository extends JpaRepository<ExamenSolicitud, Long> {
    List<ExamenSolicitud> findBySolicitudId(Long solicitudId);
    List<ExamenSolicitud> findByTipoExamenId(Long tipoExamenId);
}