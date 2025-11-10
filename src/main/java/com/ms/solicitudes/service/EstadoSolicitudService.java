package com.ms.solicitudes.service;

import com.ms.solicitudes.models.EstadoSolicitud;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.repository.EstadoSolicitudRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EstadoSolicitudService {
    private final EstadoSolicitudRepository estadoSolicitudRepository;

    public EstadoSolicitudService(EstadoSolicitudRepository estadoSolicitudRepository) {
        this.estadoSolicitudRepository = estadoSolicitudRepository;
    }

    public List<EstadoSolicitud> listarTodosEstados() {
        return estadoSolicitudRepository.findAll();
    }

    public Optional<EstadoSolicitud> obtenerEstadoPorId(Long id) {
        return estadoSolicitudRepository.findById(id);
    }

    public List<Solicitud> obtenerSolicitudesPorEstadoId(Long id) {
        return estadoSolicitudRepository.findById(id)
                .map(EstadoSolicitud::getSolicitudes)
                .orElse(Collections.emptyList());
    }

    public EstadoSolicitud crearEstado(EstadoSolicitud estadoSolicitud) {
        return estadoSolicitudRepository.save(estadoSolicitud);
    }

    public Optional<EstadoSolicitud> actualizarEstado(Long id, EstadoSolicitud estadoActualizado) {
        return estadoSolicitudRepository.findById(id)
                .map(estado -> {
                    estado.setDescripcion(estadoActualizado.getDescripcion());
                    return estadoSolicitudRepository.save(estado);
                });
    }

    public void eliminarEstado(Long id) {
        estadoSolicitudRepository.deleteById(id);
    }
}