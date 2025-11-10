package com.ms.solicitudes.service;

import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.models.Resultado;
import com.ms.solicitudes.repository.SolicitudRepository;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Optional;
import java.util.List;

@Service
public class SolicitudService {
    private final SolicitudRepository solicitudRepository;

    public SolicitudService(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public List<Solicitud> listarTodasSolicitudes() {
        return solicitudRepository.findAll();
    }

    public Optional<Solicitud> obtenerSolicitudPorId(Long id) {
        return solicitudRepository.findById(id);
    }

    public List<Resultado> obtenerResultadosPorSolicitudId(Long id) {
        return solicitudRepository.findById(id)
                .map(Solicitud::getResultados)
                .orElse(Collections.emptyList());
    }

    public Solicitud crearNuevaSolicitud(Solicitud solicitud) {
        return solicitudRepository.save(solicitud);
    }

    public Optional<Solicitud> actualizarSolicitud(Long id, Solicitud solicitudActualizada) {
        return solicitudRepository.findById(id)
                .map(solicitud -> {
                    solicitud.setUrlFotoOrden(solicitudActualizada.getUrlFotoOrden());
                    solicitud.setPaciente(solicitudActualizada.getPaciente());
                    solicitud.setEstadoSolicitud(solicitudActualizada.getEstadoSolicitud());
                    return solicitudRepository.save(solicitud);
                });
    }

    public void eliminarSolicitud(Long id) {
        solicitudRepository.deleteById(id);
    }

//    public List<Solicitud> obtenerSolicitudesPorPacienteId(Long pacienteId) {
//        return solicitudRepository.findByPacienteId(pacienteId);
//    }
//
//    public List<Solicitud> obtenerSolicitudesPorEstadoId(Long estadoId) {
//        return solicitudRepository.findByEstadoSolicitudId(estadoId);
//    }
}
