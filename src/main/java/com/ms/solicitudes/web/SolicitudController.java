package com.ms.solicitudes.web;

import com.ms.solicitudes.models.EstadoSolicitud;
import com.ms.solicitudes.models.Paciente;
import com.ms.solicitudes.models.Resultado;
import com.ms.solicitudes.models.Solicitud;
import com.ms.solicitudes.models.entity.Usuario;
import com.ms.solicitudes.service.*;
import com.ms.solicitudes.web.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {
    private final SolicitudService solicitudService;
    private final PacienteService pacienteService;
    private final EstadoSolicitudService estadoSolicitudService;
    private final NotificationService notificationService;
    private final UsuarioService usuarioService;
    
    public SolicitudController(
            SolicitudService solicitudService,
            PacienteService pacienteService,
            EstadoSolicitudService estadoSolicitudService,
            NotificationService notificationService,
            UsuarioService usuarioService) {

        this.solicitudService = solicitudService;
        this.pacienteService = pacienteService;
        this.estadoSolicitudService = estadoSolicitudService;
        this.notificationService = notificationService;
        this.usuarioService = usuarioService;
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

    @GetMapping("/{id}/resultado")
    public ResponseEntity<BaseResponse<Resultado>> obtenerResultadoPorSolicitud(@PathVariable Long id) {
        Resultado resultados = solicitudService.obtenerResultadoPorSolicitudId(id);
        BaseResponse<Resultado> response = new BaseResponse<>();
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
            EstadoSolicitud estado = estadoSolicitudService.obtenerEstadoPorId(Long.valueOf(request.getEstado_id())).get();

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
                        boolean sendMessage = !request.getEstado_id().equals(String.valueOf(solicitud.getEstadoSolicitud().getId())) ;

                        EstadoSolicitud estado = estadoSolicitudService.obtenerEstadoPorId(Long.valueOf(request.getEstado_id())).get();
                        solicitud.setUrlFotoOrden(request.getUrl_foto_orden());
                        solicitud.setEstadoSolicitud(estado);
                        Solicitud actualizada = solicitudService.crearNuevaSolicitud(solicitud);
                        if(sendMessage) this.sendMessage(solicitud.getPaciente().getId(), estado.getDescripcion());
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

    private void sendMessage(Long idPaciente, String estadoSolicitud) {
        usuarioService.getUsuarioPorPacienteId(String.valueOf(idPaciente)).flatMap(usuario -> {
            if (usuario == null || usuario.tokenFcm() == null || usuario.tokenFcm().isEmpty()) {
                System.out.println("No se encontró usuario o tokenFcm para el ID de paciente: " + idPaciente);
                return Mono.empty();
            }

            // 3. Construye la lista de tokens
            List<String> tokens = new ArrayList<>();
            tokens.add(usuario.tokenFcm());

            // 4. Construye el objeto de datos (adaptado para ser más descriptivo)
            NotificationDataInput data = new NotificationDataInput(
                    String.valueOf(idPaciente),           // solicitudId (o ID del paciente)
                    estadoSolicitud,                      // tipo (o estado)
                    "ALTA"                                // prioridad
            );

            // 5. Construye el Input principal de la notificación
            NotificacionPushInput input = new NotificacionPushInput(
                    tokens,
                    "Solicitud en estado " + estadoSolicitud,
                    "Tu solicitud ha cambiado a estado: " + estadoSolicitud,
                    data
            );

            // 6. Llama al servicio de envío de notificación (devuelve un Mono<NotificationResponse>)
            return notificationService.sendNotification(input);
        })

        // 7. SUSCRIBE: Inicia la ejecución del flujo y maneja el resultado
        // Se debe llamar a subscribe() cuando el método padre es 'void'.
        .subscribe(
                // 7a. onNext (éxito): Se ejecuta cuando la notificación fue enviada (incluso si el campo success es false)
                response -> {
                    if (Boolean.TRUE.equals(response.success())) {
                        System.out.println("Notificación enviada con éxito al paciente " + idPaciente + ". Mensaje: " + response.message());
                    } else {
                        System.err.println("Notificación enviada con fallo (GraphQL success=false) al paciente " + idPaciente + ". Error: " + response.message());
                    }
                },
                // 7b. onError (error técnico): Se ejecuta si falla la conexión o el GraphQlClient
                error -> System.err.println("Error técnico al procesar notificación para paciente " + idPaciente + ": " + error.getMessage())
        );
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
