package com.ms.solicitudes.web;

import com.ms.solicitudes.models.EstadoSolicitud;
import com.ms.solicitudes.models.Paciente;
import com.ms.solicitudes.models.Resultado;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.service.EstadoSolicitudService;
import com.ms.solicitudes.service.PacienteService;
import com.ms.solicitudes.service.SolicitudService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.SolicitudRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {
    private final SolicitudService solicitudService;
    private final PacienteService pacienteService;
    private final EstadoSolicitudService estadoSolicitudService;
    
    public SolicitudController(
            SolicitudService solicitudService,
            PacienteService pacienteService,
            EstadoSolicitudService estadoSolicitudService) {

        this.solicitudService = solicitudService;
        this.pacienteService = pacienteService;
        this.estadoSolicitudService = estadoSolicitudService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<Solicitud>>> listarTodas() {
        List<Solicitud> solicitudes = solicitudService.listarTodasSolicitudes();
        BaseResponse<List<Solicitud>> response = new BaseResponse<>();
        response.setData(solicitudes);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Lista de solicitudes");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Solicitud>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<Solicitud> response = new BaseResponse<>();
        return solicitudService.obtenerSolicitudPorId(id)
                .map(solicitud -> {
                    response.setData(solicitud);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Solicitud encontrada");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Solicitud no encontrada");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @GetMapping("/{id}/resultados")
    public ResponseEntity<BaseResponse<List<Resultado>>> obtenerResultadosPorSolicitud(@PathVariable Long id) {
        List<Resultado> resultados = solicitudService.obtenerResultadosPorSolicitudId(id);
        BaseResponse<List<Resultado>> response = new BaseResponse<>();
        response.setData(resultados);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Resultados de la solicitud");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BaseResponse<Solicitud>> crearSolicitud(@RequestBody SolicitudRequest request) {
        BaseResponse<Solicitud> response = new BaseResponse<>();
        try {
            Solicitud nuevaSolicitud = new Solicitud();
            Paciente paciente = pacienteService.obtenerPacientePorId(Long.valueOf(request.getPaciente_id())).get();
            EstadoSolicitud estado = estadoSolicitudService.obtenerEstadoPorId(Long.valueOf(request.getEsetado_id())).get();

            nuevaSolicitud.setPaciente(paciente);
            nuevaSolicitud.setUrlFotoOrden(request.getUrl_foto_orden());
            nuevaSolicitud.setEstadoSolicitud(estado);

            Solicitud creada = solicitudService.crearNuevaSolicitud(nuevaSolicitud);
            response.setData(creada);
            response.setStatusCode(HttpStatus.CREATED.value());
            response.setMessage("Solicitud creada");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            response.setStatusCode(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Error al crear la solicitud: " + e.getMessage());
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Solicitud>> actualizarSolicitud(@PathVariable Long id, @RequestBody SolicitudRequest request) {
        BaseResponse<Solicitud> response = new BaseResponse<>();
        try {
            return solicitudService.obtenerSolicitudPorId(id)
                    .map(solicitud -> {
                        EstadoSolicitud estado = estadoSolicitudService.obtenerEstadoPorId(Long.valueOf(request.getEsetado_id())).get();
                        solicitud.setUrlFotoOrden(request.getUrl_foto_orden());
                        solicitud.setEstadoSolicitud(estado);
                        
                        Solicitud actualizada = solicitudService.crearNuevaSolicitud(solicitud);
                        response.setData(actualizada);
                        response.setStatusCode(HttpStatus.OK.value());
                        response.setMessage("Solicitud actualizada");
                        return ResponseEntity.ok(response);
                    })
                    .orElseGet(() -> {
                        response.setStatusCode(HttpStatus.NOT_FOUND.value());
                        response.setMessage("Solicitud no encontrada");
                        response.setData(null);
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                    });
        } catch (Exception e) {
            response.setStatusCode(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Error al actualizar la solicitud: " + e.getMessage());
            response.setData(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminarSolicitud(@PathVariable Long id) {
        solicitudService.eliminarSolicitud(id);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Solicitud eliminada");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}
