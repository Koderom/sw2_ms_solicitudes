package com.ms.solicitudes.service;

import com.ms.solicitudes.models.ExamenSolicitud;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.models.TipoExamen;
import com.ms.solicitudes.repository.ExamenSolicitudRepository;
import com.ms.solicitudes.repository.SolicitudRepository;
import com.ms.solicitudes.repository.TipoExamenRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ExamenSolicitudService {
    private final ExamenSolicitudRepository examenSolicitudRepository;
    private final SolicitudRepository solicitudRepository;
    private final TipoExamenRepository tipoExamenRepository;

    public ExamenSolicitudService(ExamenSolicitudRepository examenSolicitudRepository,
                                SolicitudRepository solicitudRepository,
                                TipoExamenRepository tipoExamenRepository) {
        this.examenSolicitudRepository = examenSolicitudRepository;
        this.solicitudRepository = solicitudRepository;
        this.tipoExamenRepository = tipoExamenRepository;
    }

    public List<ExamenSolicitud> listarTodos() {
        return examenSolicitudRepository.findAll();
    }

    public List<ExamenSolicitud> listarPorSolicitud(Long solicitudId) {
        return examenSolicitudRepository.findBySolicitudId(solicitudId);
    }

    public List<ExamenSolicitud> listarPorTipoExamen(Long tipoExamenId) {
        return examenSolicitudRepository.findByTipoExamenId(tipoExamenId);
    }

    public Optional<ExamenSolicitud> obtenerPorId(Long id) {
        return examenSolicitudRepository.findById(id);
    }

    public Optional<ExamenSolicitud> crear(Long solicitudId, Long tipoExamenId) {
        Optional<Solicitud> solicitud = solicitudRepository.findById(solicitudId);
        Optional<TipoExamen> tipoExamen = tipoExamenRepository.findById(tipoExamenId);

        if (solicitud.isEmpty() || tipoExamen.isEmpty()) {
            return Optional.empty();
        }

        ExamenSolicitud examenSolicitud = new ExamenSolicitud();
        examenSolicitud.setSolicitud(solicitud.get());
        examenSolicitud.setTipoExamen(tipoExamen.get());

        return Optional.of(examenSolicitudRepository.save(examenSolicitud));
    }

    public Optional<ExamenSolicitud> actualizar(Long id, Long solicitudId, Long tipoExamenId) {
        Optional<Solicitud> solicitud = solicitudRepository.findById(solicitudId);
        Optional<TipoExamen> tipoExamen = tipoExamenRepository.findById(tipoExamenId);

        if (solicitud.isEmpty() || tipoExamen.isEmpty()) {
            return Optional.empty();
        }

        return examenSolicitudRepository.findById(id)
                .map(existente -> {
                    existente.setSolicitud(solicitud.get());
                    existente.setTipoExamen(tipoExamen.get());
                    return examenSolicitudRepository.save(existente);
                });
    }

    public void eliminar(Long id) {
        examenSolicitudRepository.deleteById(id);
    }

    public void eliminarPorSolicitud(Long solicitudId) {
        List<ExamenSolicitud> examenes = examenSolicitudRepository.findBySolicitudId(solicitudId);
        examenSolicitudRepository.deleteAll(examenes);
    }
}