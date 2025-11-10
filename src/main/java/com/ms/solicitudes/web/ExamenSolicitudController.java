package com.ms.solicitudes.web;

import com.ms.solicitudes.models.ExamenSolicitud;
import com.ms.solicitudes.service.ExamenSolicitudService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.ExamenSolicitudRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/examenes-solicitud")
public class ExamenSolicitudController {
    private final ExamenSolicitudService examenSolicitudService;

    public ExamenSolicitudController(ExamenSolicitudService examenSolicitudService) {
        this.examenSolicitudService = examenSolicitudService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<ExamenSolicitud>>> listarTodos() {
        BaseResponse<List<ExamenSolicitud>> response = new BaseResponse<>();
        response.setData(examenSolicitudService.listarTodos());
        response.setMessage("Lista de exámenes de solicitud");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/solicitud/{solicitudId}")
    public ResponseEntity<BaseResponse<List<ExamenSolicitud>>> listarPorSolicitud(@PathVariable Long solicitudId) {
        BaseResponse<List<ExamenSolicitud>> response = new BaseResponse<>();
        response.setData(examenSolicitudService.listarPorSolicitud(solicitudId));
        response.setMessage("Lista de exámenes por solicitud");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tipo-examen/{tipoExamenId}")
    public ResponseEntity<BaseResponse<List<ExamenSolicitud>>> listarPorTipoExamen(@PathVariable Long tipoExamenId) {
        BaseResponse<List<ExamenSolicitud>> response = new BaseResponse<>();
        response.setData(examenSolicitudService.listarPorTipoExamen(tipoExamenId));
        response.setMessage("Lista de exámenes por tipo");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ExamenSolicitud>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<ExamenSolicitud> response = new BaseResponse<>();
        return examenSolicitudService.obtenerPorId(id)
                .map(examenSolicitud -> {
                    response.setData(examenSolicitud);
                    response.setMessage("Examen de solicitud encontrado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Examen de solicitud no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ExamenSolicitud>> crear(@RequestBody ExamenSolicitudRequest request) {
        BaseResponse<ExamenSolicitud> response = new BaseResponse<>();
        return examenSolicitudService.crear(request.getSolicitudId(), request.getTipoExamenId())
                .map(examenSolicitud -> {
                    response.setData(examenSolicitud);
                    response.setMessage("Examen de solicitud creado");
                    response.setStatusCode(HttpStatus.CREATED.value());
                    return ResponseEntity.status(HttpStatus.CREATED).body(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Solicitud o tipo de examen no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<ExamenSolicitud>> actualizar(
            @PathVariable Long id,
            @RequestBody ExamenSolicitudRequest request) {
        
        BaseResponse<ExamenSolicitud> response = new BaseResponse<>();
        return examenSolicitudService.actualizar(id, request.getSolicitudId(), request.getTipoExamenId())
                .map(examenSolicitud -> {
                    response.setData(examenSolicitud);
                    response.setMessage("Examen de solicitud actualizado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Examen de solicitud, solicitud o tipo de examen no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        BaseResponse<Void> response = new BaseResponse<>();
        examenSolicitudService.eliminar(id);
        response.setMessage("Examen de solicitud eliminado");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/solicitud/{solicitudId}")
    public ResponseEntity<BaseResponse<Void>> eliminarPorSolicitud(@PathVariable Long solicitudId) {
        BaseResponse<Void> response = new BaseResponse<>();
        examenSolicitudService.eliminarPorSolicitud(solicitudId);
        response.setMessage("Exámenes de la solicitud eliminados");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }
}