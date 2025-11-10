package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.TipoLaboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TipoLaboratorioRepository extends JpaRepository<TipoLaboratorio, Long> {
    List<TipoLaboratorio> findByEstadoTrue();
}