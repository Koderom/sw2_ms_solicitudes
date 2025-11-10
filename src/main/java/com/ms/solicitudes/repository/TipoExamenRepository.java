package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.TipoExamen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TipoExamenRepository extends JpaRepository<TipoExamen, Long> {
    List<TipoExamen> findByEstadoTrue();
    List<TipoExamen> findByTipoLaboratorioId(Long tipoLaboratorioId);
    List<TipoExamen> findByTipoLaboratorioIdAndEstadoTrue(Long tipoLaboratorioId);
}