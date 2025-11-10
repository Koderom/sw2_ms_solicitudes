package com.ms.solicitudes.service;

import com.ms.solicitudes.models.TipoExamen;
import com.ms.solicitudes.models.TipoLaboratorio;
import com.ms.solicitudes.repository.TipoExamenRepository;
import com.ms.solicitudes.repository.TipoLaboratorioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TipoExamenService {
    private final TipoExamenRepository tipoExamenRepository;
    private final TipoLaboratorioRepository tipoLaboratorioRepository;

    public TipoExamenService(TipoExamenRepository tipoExamenRepository,
                           TipoLaboratorioRepository tipoLaboratorioRepository) {
        this.tipoExamenRepository = tipoExamenRepository;
        this.tipoLaboratorioRepository = tipoLaboratorioRepository;
    }

    public List<TipoExamen> listarTodos() {
        return tipoExamenRepository.findAll();
    }

    public List<TipoExamen> listarActivos() {
        return tipoExamenRepository.findByEstadoTrue();
    }

    public List<TipoExamen> listarPorTipoLaboratorio(Long tipoLaboratorioId) {
        return tipoExamenRepository.findByTipoLaboratorioId(tipoLaboratorioId);
    }

    public List<TipoExamen> listarActivosPorTipoLaboratorio(Long tipoLaboratorioId) {
        return tipoExamenRepository.findByTipoLaboratorioIdAndEstadoTrue(tipoLaboratorioId);
    }

    public Optional<TipoExamen> obtenerPorId(Long id) {
        return tipoExamenRepository.findById(id);
    }

    public Optional<TipoExamen> crear(TipoExamen tipoExamen, Long tipoLaboratorioId) {
        return tipoLaboratorioRepository.findById(tipoLaboratorioId)
                .map(tipoLaboratorio -> {
                    tipoExamen.setTipoLaboratorio(tipoLaboratorio);
                    tipoExamen.setEstado(true); // Por defecto activo
                    return tipoExamenRepository.save(tipoExamen);
                });
    }

    public Optional<TipoExamen> actualizar(Long id, TipoExamen tipoExamen, Long tipoLaboratorioId) {
        Optional<TipoLaboratorio> tipoLaboratorio = tipoLaboratorioRepository.findById(tipoLaboratorioId);
        if (tipoLaboratorio.isEmpty()) {
            return Optional.empty();
        }

        return tipoExamenRepository.findById(id)
                .map(existente -> {
                    existente.setDescripcion(tipoExamen.getDescripcion());
                    existente.setEstado(tipoExamen.getEstado());
                    existente.setTipoLaboratorio(tipoLaboratorio.get());
                    return tipoExamenRepository.save(existente);
                });
    }

    public void eliminar(Long id) {
        tipoExamenRepository.deleteById(id);
    }

    public Optional<TipoExamen> cambiarEstado(Long id, Boolean estado) {
        return tipoExamenRepository.findById(id)
                .map(existente -> {
                    existente.setEstado(estado);
                    return tipoExamenRepository.save(existente);
                });
    }
}