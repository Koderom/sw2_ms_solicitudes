package com.ms.solicitudes.web;

import com.ms.solicitudes.models.TipoExamen;
import com.ms.solicitudes.service.TipoExamenService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.TipoExamenRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-examen")
public class TipoExamenController {
    private final TipoExamenService tipoExamenService;

    public TipoExamenController(TipoExamenService tipoExamenService) {
        this.tipoExamenService = tipoExamenService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<TipoExamen>>> listarTodos() {
        BaseResponse<List<TipoExamen>> response = new BaseResponse<>();
        response.setData(tipoExamenService.listarTodos());
        response.setMessage("Lista de tipos de examen");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/activos")
    public ResponseEntity<BaseResponse<List<TipoExamen>>> listarActivos() {
        BaseResponse<List<TipoExamen>> response = new BaseResponse<>();
        response.setData(tipoExamenService.listarActivos());
        response.setMessage("Lista de tipos de examen activos");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/laboratorio/{laboratorioId}")
    public ResponseEntity<BaseResponse<List<TipoExamen>>> listarPorLaboratorio(@PathVariable Long laboratorioId) {
        BaseResponse<List<TipoExamen>> response = new BaseResponse<>();
        response.setData(tipoExamenService.listarPorTipoLaboratorio(laboratorioId));
        response.setMessage("Lista de tipos de examen por laboratorio");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/laboratorio/{laboratorioId}/activos")
    public ResponseEntity<BaseResponse<List<TipoExamen>>> listarActivosPorLaboratorio(@PathVariable Long laboratorioId) {
        BaseResponse<List<TipoExamen>> response = new BaseResponse<>();
        response.setData(tipoExamenService.listarActivosPorTipoLaboratorio(laboratorioId));
        response.setMessage("Lista de tipos de examen activos por laboratorio");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<TipoExamen>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<TipoExamen> response = new BaseResponse<>();
        return tipoExamenService.obtenerPorId(id)
                .map(tipoExamen -> {
                    response.setData(tipoExamen);
                    response.setMessage("Tipo de examen encontrado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de examen no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PostMapping
    public ResponseEntity<BaseResponse<TipoExamen>> crear(@RequestBody TipoExamenRequest request) {
        BaseResponse<TipoExamen> response = new BaseResponse<>();
        return tipoExamenService.crear(request.toEntity(), request.getTipoLaboratorioId())
                .map(tipoExamen -> {
                    response.setData(tipoExamen);
                    response.setMessage("Tipo de examen creado");
                    response.setStatusCode(HttpStatus.CREATED.value());
                    return ResponseEntity.status(HttpStatus.CREATED).body(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de laboratorio no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<TipoExamen>> actualizar(
            @PathVariable Long id,
            @RequestBody TipoExamenRequest request) {
        
        BaseResponse<TipoExamen> response = new BaseResponse<>();
        return tipoExamenService.actualizar(id, request.toEntity(), request.getTipoLaboratorioId())
                .map(tipoExamen -> {
                    response.setData(tipoExamen);
                    response.setMessage("Tipo de examen actualizado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de examen o laboratorio no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<BaseResponse<TipoExamen>> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Boolean estado) {
        
        BaseResponse<TipoExamen> response = new BaseResponse<>();
        return tipoExamenService.cambiarEstado(id, estado)
                .map(tipoExamen -> {
                    response.setData(tipoExamen);
                    response.setMessage("Estado actualizado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de examen no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        BaseResponse<Void> response = new BaseResponse<>();
        tipoExamenService.eliminar(id);
        response.setMessage("Tipo de examen eliminado");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }
}