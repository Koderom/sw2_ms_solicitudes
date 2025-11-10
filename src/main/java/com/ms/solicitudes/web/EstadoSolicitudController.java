package com.ms.solicitudes.web;

import com.ms.solicitudes.models.EstadoSolicitud;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.service.EstadoSolicitudService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.EstadoSolicitudRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estados-solicitud")
public class EstadoSolicitudController {
    private final EstadoSolicitudService estadoSolicitudService;

    public EstadoSolicitudController(EstadoSolicitudService estadoSolicitudService) {
        this.estadoSolicitudService = estadoSolicitudService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<EstadoSolicitud>>> listarTodos() {
        List<EstadoSolicitud> estados = estadoSolicitudService.listarTodosEstados();
        BaseResponse<List<EstadoSolicitud>> response = new BaseResponse<>();
        response.setData(estados);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Lista de estados de solicitud");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<EstadoSolicitud>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<EstadoSolicitud> response = new BaseResponse<>();
        return estadoSolicitudService.obtenerEstadoPorId(id)
                .map(estado -> {
                    response.setData(estado);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Estado de solicitud encontrado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Estado de solicitud no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @GetMapping("/{id}/solicitudes")
    public ResponseEntity<BaseResponse<List<Solicitud>>> obtenerSolicitudesPorEstado(@PathVariable Long id) {
        List<Solicitud> solicitudes = estadoSolicitudService.obtenerSolicitudesPorEstadoId(id);
        BaseResponse<List<Solicitud>> response = new BaseResponse<>();
        response.setData(solicitudes);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Solicitudes del estado");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BaseResponse<EstadoSolicitud>> crear(@RequestBody EstadoSolicitudRequest request) {
        EstadoSolicitud estado = new EstadoSolicitud();
        estado.setDescripcion(request.getDescripcion());
        EstadoSolicitud creado = estadoSolicitudService.crearEstado(estado);
        
        BaseResponse<EstadoSolicitud> response = new BaseResponse<>();
        response.setData(creado);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Estado de solicitud creado");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<EstadoSolicitud>> actualizar(@PathVariable Long id, @RequestBody EstadoSolicitudRequest request) {
        BaseResponse<EstadoSolicitud> response = new BaseResponse<>();
        EstadoSolicitud estadoActualizado = new EstadoSolicitud();
        estadoActualizado.setDescripcion(request.getDescripcion());
        
        return estadoSolicitudService.actualizarEstado(id, estadoActualizado)
                .map(estado -> {
                    response.setData(estado);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Estado de solicitud actualizado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Estado de solicitud no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        estadoSolicitudService.eliminarEstado(id);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Estado de solicitud eliminado");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}