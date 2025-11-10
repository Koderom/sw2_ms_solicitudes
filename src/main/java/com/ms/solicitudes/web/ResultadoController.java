package com.ms.solicitudes.web;

import com.ms.solicitudes.models.Resultado;
import com.ms.solicitudes.service.ResultadoService;
import com.ms.solicitudes.web.dto.BaseResponse;
import com.ms.solicitudes.web.dto.ResultadoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resultados")
public class ResultadoController {
    private final ResultadoService resultadoService;

    public ResultadoController(ResultadoService resultadoService) {
        this.resultadoService = resultadoService;
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<Resultado>>> listarTodos() {
        List<Resultado> resultados = resultadoService.listarTodosResultados();
        BaseResponse<List<Resultado>> response = new BaseResponse<>();
        response.setData(resultados);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Lista de resultados");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Resultado>> obtenerPorId(@PathVariable Long id) {
        BaseResponse<Resultado> response = new BaseResponse<>();
        return resultadoService.obtenerResultadoPorId(id)
                .map(resultado -> {
                    response.setData(resultado);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Resultado encontrado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Resultado no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @GetMapping("/solicitud/{solicitudId}")
    public ResponseEntity<BaseResponse<List<Resultado>>> obtenerPorSolicitudId(@PathVariable Long solicitudId) {
        List<Resultado> resultados = resultadoService.obtenerResultadosPorSolicitudId(solicitudId);
        BaseResponse<List<Resultado>> response = new BaseResponse<>();
        response.setData(resultados);
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Resultados de la solicitud");
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<BaseResponse<Resultado>> crear(@RequestBody ResultadoRequest request) {
        Resultado resultado = new Resultado();
        resultado.setUrlPdfResultado(request.getUrl_pdf_resultado());
        // Aquí deberías buscar la solicitud por ID y asignarla
        Resultado creado = resultadoService.crearResultado(resultado);
        
        BaseResponse<Resultado> response = new BaseResponse<>();
        response.setData(creado);
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Resultado creado");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Resultado>> actualizar(@PathVariable Long id, @RequestBody ResultadoRequest request) {
        BaseResponse<Resultado> response = new BaseResponse<>();
        return resultadoService.obtenerResultadoPorId(id)
                .map(resultado -> {
                    resultado.setUrlPdfResultado(request.getUrl_pdf_resultado());
                    Resultado actualizado = resultadoService.crearResultado(resultado);
                    response.setData(actualizado);
                    response.setStatusCode(HttpStatus.OK.value());
                    response.setMessage("Resultado actualizado");
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    response.setStatusCode(HttpStatus.NOT_FOUND.value());
                    response.setMessage("Resultado no encontrado");
                    response.setData(null);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> eliminar(@PathVariable Long id) {
        resultadoService.eliminarResultado(id);
        BaseResponse<Void> response = new BaseResponse<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Resultado eliminado");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}