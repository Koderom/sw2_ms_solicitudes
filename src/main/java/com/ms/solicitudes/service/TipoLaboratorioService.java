package com.ms.solicitudes.service;

import com.ms.solicitudes.models.TipoLaboratorio;
import com.ms.solicitudes.repository.TipoLaboratorioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TipoLaboratorioService {
    private final TipoLaboratorioRepository tipoLaboratorioRepository;

    public TipoLaboratorioService(TipoLaboratorioRepository tipoLaboratorioRepository) {
        this.tipoLaboratorioRepository = tipoLaboratorioRepository;
    }

    public List<TipoLaboratorio> listarTodos() {
        return tipoLaboratorioRepository.findAll();
    }

    public List<TipoLaboratorio> listarActivos() {
        return tipoLaboratorioRepository.findByEstadoTrue();
    }

    public Optional<TipoLaboratorio> obtenerPorId(Long id) {
        return tipoLaboratorioRepository.findById(id);
    }

    public TipoLaboratorio crear(TipoLaboratorio tipoLaboratorio) {
        tipoLaboratorio.setEstado(true); // Por defecto activo
        return tipoLaboratorioRepository.save(tipoLaboratorio);
    }

    public Optional<TipoLaboratorio> actualizar(Long id, TipoLaboratorio tipoLaboratorio) {
        return tipoLaboratorioRepository.findById(id)
                .map(existente -> {
                    existente.setDescripcion(tipoLaboratorio.getDescripcion());
                    existente.setEstado(tipoLaboratorio.getEstado());
                    return tipoLaboratorioRepository.save(existente);
                });
    }

    public void eliminar(Long id) {
        tipoLaboratorioRepository.deleteById(id);
    }

    public Optional<TipoLaboratorio> cambiarEstado(Long id, Boolean estado) {
        return tipoLaboratorioRepository.findById(id)
                .map(existente -> {
                    existente.setEstado(estado);
                    return tipoLaboratorioRepository.save(existente);
                });
    }
}