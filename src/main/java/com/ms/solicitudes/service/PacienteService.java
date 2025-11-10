package com.ms.solicitudes.service;

import com.ms.solicitudes.models.Paciente;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<Paciente> listarTodosPacientes() {
        return pacienteRepository.findAll();
    }

    public Optional<Paciente> obtenerPacientePorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public List<Solicitud> obtenerSolicitudesPorPacienteId(Long id) {
        return pacienteRepository.findById(id)
                .map(Paciente::getSolicitudes)
                .orElse(Collections.emptyList());
    }

    public Paciente crearPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public Optional<Paciente> actualizarPaciente(Long id, Paciente pacienteActualizado) {
        return pacienteRepository.findById(id)
                .map(paciente -> {
                    paciente.setNombre(pacienteActualizado.getNombre());
                    paciente.setApellido(pacienteActualizado.getApellido());
                    paciente.setDireccion(pacienteActualizado.getDireccion());
                    paciente.setCorreo(pacienteActualizado.getCorreo());
                    paciente.setTelefono(pacienteActualizado.getTelefono());
                    paciente.setFechaNacimiento(pacienteActualizado.getFechaNacimiento());
                    return pacienteRepository.save(paciente);
                });
    }

    public void eliminarPaciente(Long id) {
        pacienteRepository.deleteById(id);
    }
}