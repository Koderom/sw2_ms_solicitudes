package com.ms.solicitudes.config;

import com.ms.solicitudes.models.EstadoSolicitud;
import com.ms.solicitudes.repository.EstadoSolicitudRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(EstadoSolicitudRepository estadoSolicitudRepository) {
        return args -> {
            // Verificar si ya existen estados para no duplicar
            if (estadoSolicitudRepository.count() == 0) {
                // Crear los estados base
                EstadoSolicitud pendiente = new EstadoSolicitud();
                pendiente.setDescripcion("Pendiente");

                EstadoSolicitud enProceso = new EstadoSolicitud();
                enProceso.setDescripcion("En Proceso");

                EstadoSolicitud finalizado = new EstadoSolicitud();
                finalizado.setDescripcion("Finalizado");

                // Guardar todos los estados
                List<EstadoSolicitud> estados = Arrays.asList(pendiente, enProceso, finalizado);
                estadoSolicitudRepository.saveAll(estados);

                System.out.println("Base de datos inicializada con estados de solicitud");
            }
        };
    }
}