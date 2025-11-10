package com.ms.solicitudes.web;

import com.ms.solicitudes.models.TipoLaboratorio;
import com.ms.solicitudes.service.TipoLaboratorioService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.TipoLaboratorioRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-laboratorio")
public class TipoLaboratorioController {
    private final TipoLaboratorioService tipoLaboratorioService;

    public TipoLaboratorioController(TipoLaboratorioService tipoLaboratorioService) {
        this.tipoLaboratorioService = tipoLaboratorioService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<TipoLaboratorio>>> listarTodos() {
        BaseResponse<List<TipoLaboratorio>> response = new BaseResponse<>();
        response.setData(tipoLaboratorioService.listarTodos());
        response.setMessage("Lista de tipos de laboratorio");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/activos")
    public ResponseEntity<BaseResponse<List<TipoLaboratorio>>> listarActivos() {
        BaseResponse<List<TipoLaboratorio>> response = new BaseResponse<>();
        response.setData(tipoLaboratorioService.listarActivos());
        response.setMessage("Lista de tipos de laboratorio activos");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<TipoLaboratorio>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<TipoLaboratorio> response = new BaseResponse<>();
        return tipoLaboratorioService.obtenerPorId(id)
                .map(tipoLab -> {
                    response.setData(tipoLab);
                    response.setMessage("Tipo de laboratorio encontrado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de laboratorio no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PostMapping
    public ResponseEntity<BaseResponse<TipoLaboratorio>> crear(@RequestBody TipoLaboratorioRequest request) {
        BaseResponse<TipoLaboratorio> response = new BaseResponse<>();
        TipoLaboratorio tipoLab = tipoLaboratorioService.crear(request.toEntity());
        response.setData(tipoLab);
        response.setMessage("Tipo de laboratorio creado");
        response.setStatusCode(HttpStatus.CREATED.value());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<TipoLaboratorio>> actualizar(
            @PathVariable Long id,
            @RequestBody TipoLaboratorioRequest request) {
        
        BaseResponse<TipoLaboratorio> response = new BaseResponse<>();
        return tipoLaboratorioService.actualizar(id, request.toEntity())
                .map(tipoLab -> {
                    response.setData(tipoLab);
                    response.setMessage("Tipo de laboratorio actualizado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de laboratorio no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<BaseResponse<TipoLaboratorio>> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Boolean estado) {
        
        BaseResponse<TipoLaboratorio> response = new BaseResponse<>();
        return tipoLaboratorioService.cambiarEstado(id, estado)
                .map(tipoLab -> {
                    response.setData(tipoLab);
                    response.setMessage("Estado actualizado");
                    response.setStatusCode(HttpStatus.OK.value());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setMessage("Tipo de laboratorio no encontrado");
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        BaseResponse<Void> response = new BaseResponse<>();
        tipoLaboratorioService.eliminar(id);
        response.setMessage("Tipo de laboratorio eliminado");
        response.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.ok(response);
    }
}