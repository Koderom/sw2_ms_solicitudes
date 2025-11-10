package com.ms.solicitudes.web;

import com.ms.solicitudes.models.Paciente;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.service.PacienteService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.PacienteRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<Paciente>>> listarTodos() {
        List<Paciente> pacientes = pacienteService.listarTodosPacientes();
        BaseResponse<List<Paciente>> response = new BaseResponse<>();
        response.setData(pacientes);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Lista de pacientes");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Paciente>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<Paciente> response = new BaseResponse<>();
        return pacienteService.obtenerPacientePorId(id)
                .map(paciente -> {
                    response.setData(paciente);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Paciente encontrado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Paciente no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @GetMapping("/{id}/solicitudes")
    public ResponseEntity<BaseResponse<List<Solicitud>>> obtenerSolicitudesPorPaciente(@PathVariable Long id) {
        BaseResponse<List<Solicitud>> response = new BaseResponse<>();
        List<Solicitud> solicitudes = pacienteService.obtenerSolicitudesPorPacienteId(id);
        response.setData(solicitudes);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Solicitudes del paciente");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BaseResponse<Paciente>> crear(@RequestBody PacienteRequest paciente) {
        Paciente creado = pacienteService.crearPaciente(paciente.toEntity());
        BaseResponse<Paciente> response = new BaseResponse<>();
        response.setData(creado);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Paciente creado");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Paciente>> actualizar(@PathVariable Long id, @RequestBody PacienteRequest paciente) {
        BaseResponse<Paciente> response = new BaseResponse<>();
        return pacienteService.actualizarPaciente(id, paciente.toEntity())
                .map(actualizado -> {
                    response.setData(actualizado);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Paciente actualizado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Paciente no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        pacienteService.eliminarPaciente(id);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Paciente eliminado");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}