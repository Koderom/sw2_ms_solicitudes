package com.ms.solicitudes.service;

import com.ms.solicitudes.models.Resultado;
import com.ms.solicitudes.repository.ResultadoRepository;
import com.ms.solicitudes.repository.SolicitudRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultadoService {
    private final ResultadoRepository resultadoRepository;
    private final SolicitudRepository solicitudRepository;

    public ResultadoService(ResultadoRepository resultadoRepository, SolicitudRepository solicitudRepository) {
        this.resultadoRepository = resultadoRepository;
        this.solicitudRepository = solicitudRepository;
    }

    public List<Resultado> listarTodosResultados() {
        return resultadoRepository.findAll();
    }

    public Optional<Resultado> obtenerResultadoPorId(Long id) {
        return resultadoRepository.findById(id);
    }

    public List<Resultado> obtenerResultadosPorSolicitudId(Long solicitudId) {
        return resultadoRepository.findBySolicitudId(solicitudId);
    }

    public Resultado crearResultado(Resultado resultado) {
        return resultadoRepository.save(resultado);
    }

    public Optional<Resultado> actualizarResultado(Long id, Resultado resultadoActualizado) {
        return resultadoRepository.findById(id)
                .map(resultado -> {
                    resultado.setUrlPdfResultado(resultadoActualizado.getUrlPdfResultado());
                    resultado.setSolicitud(resultadoActualizado.getSolicitud());
                    return resultadoRepository.save(resultado);
                });
    }

    public void eliminarResultado(Long id) {
        resultadoRepository.deleteById(id);
    }
}