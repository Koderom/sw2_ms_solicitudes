package com.ms.solicitudes.config;

import com.ms.solicitudes.models.*;
import com.ms.solicitudes.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            EstadoSolicitudRepository estadoSolicitudRepository,
            TipoLaboratorioRepository tipoLaboratorioRepository,
            TipoExamenRepository tipoExamenRepository,
            PacienteRepository pacienteRepository,
            SolicitudRepository solicitudRepository,
            ExamenSolicitudRepository examenSolicitudRepository) {
        
        return args -> {

            // 1. Inicializar Estados de Solicitud
            if (estadoSolicitudRepository.count() == 0) {
                EstadoSolicitud pendiente = new EstadoSolicitud();
                pendiente.setDescripcion("Pendiente");
                EstadoSolicitud enProceso = new EstadoSolicitud();
                enProceso.setDescripcion("En Proceso");
                EstadoSolicitud finalizado = new EstadoSolicitud();
                finalizado.setDescripcion("Finalizado");
                List<EstadoSolicitud> estados = Arrays.asList(pendiente, enProceso, finalizado);
                estadoSolicitudRepository.saveAll(estados);

                System.out.println("✓ Estados de solicitud inicializados");
            }

            // 2. Inicializar Tipos de Laboratorio (al menos 3)
            if (tipoLaboratorioRepository.count() == 0) {
                TipoLaboratorio labClinico = new TipoLaboratorio();
                labClinico.setDescripcion("Laboratorio Clínico");
                labClinico.setEstado(true);

                TipoLaboratorio labQuimico = new TipoLaboratorio();
                labQuimico.setDescripcion("Laboratorio Químico");
                labQuimico.setEstado(true);

                TipoLaboratorio labMicrobiologia = new TipoLaboratorio();
                labMicrobiologia.setDescripcion("Laboratorio de Microbiología");
                labMicrobiologia.setEstado(true);

                List<TipoLaboratorio> laboratorios = Arrays.asList(labClinico, labQuimico, labMicrobiologia);
                tipoLaboratorioRepository.saveAll(laboratorios);

                System.out.println("✓ 3 Tipos de laboratorio inicializados");
            }

            // 3. Inicializar Tipos de Examen (al menos 10)
            if (tipoExamenRepository.count() == 0) {
                List<TipoLaboratorio> laboratorios = tipoLaboratorioRepository.findAll();
                List<TipoExamen> examenes = new ArrayList<>();

                // Exámenes para Laboratorio Clínico (4 exámenes)
                if (laboratorios.size() > 0) {
                    TipoExamen hemograma = new TipoExamen();
                    hemograma.setDescripcion("Hemograma");
                    hemograma.setEstado(true);
                    hemograma.setTipoLaboratorio(laboratorios.get(0));
                    examenes.add(hemograma);

                    TipoExamen glucosa = new TipoExamen();
                    glucosa.setDescripcion("Glucosa en sangre");
                    glucosa.setEstado(true);
                    glucosa.setTipoLaboratorio(laboratorios.get(0));
                    examenes.add(glucosa);

                    TipoExamen colesterol = new TipoExamen();
                    colesterol.setDescripcion("Colesterol total");
                    colesterol.setEstado(true);
                    colesterol.setTipoLaboratorio(laboratorios.get(0));
                    examenes.add(colesterol);

                    TipoExamen trigliceridos = new TipoExamen();
                    trigliceridos.setDescripcion("Triglicéridos");
                    trigliceridos.setEstado(true);
                    trigliceridos.setTipoLaboratorio(laboratorios.get(0));
                    examenes.add(trigliceridos);
                }

                // Exámenes para Laboratorio Químico (3 exámenes)
                if (laboratorios.size() > 1) {
                    TipoExamen analisisOrina = new TipoExamen();
                    analisisOrina.setDescripcion("Análisis de orina");
                    analisisOrina.setEstado(true);
                    analisisOrina.setTipoLaboratorio(laboratorios.get(1));
                    examenes.add(analisisOrina);

                    TipoExamen pruebaHigado = new TipoExamen();
                    pruebaHigado.setDescripcion("Pruebas de función hepática");
                    pruebaHigado.setEstado(true);
                    pruebaHigado.setTipoLaboratorio(laboratorios.get(1));
                    examenes.add(pruebaHigado);

                    TipoExamen pruebaRinones = new TipoExamen();
                    pruebaRinones.setDescripcion("Pruebas de función renal");
                    pruebaRinones.setEstado(true);
                    pruebaRinones.setTipoLaboratorio(laboratorios.get(1));
                    examenes.add(pruebaRinones);
                }

                // Exámenes para Laboratorio de Microbiología (3 exámenes)
                if (laboratorios.size() > 2) {
                    TipoExamen cultivo = new TipoExamen();
                    cultivo.setDescripcion("Cultivo bacteriano");
                    cultivo.setEstado(true);
                    cultivo.setTipoLaboratorio(laboratorios.get(2));
                    examenes.add(cultivo);

                    TipoExamen pruebaTuberculosis = new TipoExamen();
                    pruebaTuberculosis.setDescripcion("Prueba de tuberculosis");
                    pruebaTuberculosis.setEstado(true);
                    pruebaTuberculosis.setTipoLaboratorio(laboratorios.get(2));
                    examenes.add(pruebaTuberculosis);

                    TipoExamen viralSerology = new TipoExamen();
                    viralSerology.setDescripcion("Serología viral");
                    viralSerology.setEstado(true);
                    viralSerology.setTipoLaboratorio(laboratorios.get(2));
                    examenes.add(viralSerology);
                }

                tipoExamenRepository.saveAll(examenes);
                System.out.println("✓ " + examenes.size() + " Tipos de examen inicializados");
            }

            // 3.5 Inicializar Pacientes (al menos 3) si no existen
            if (pacienteRepository.count() == 0) {
                Paciente p1 = new Paciente();
                p1.setNombre("María");
                p1.setApellido("González");
                p1.setCorreo("maria.gonzalez@example.com");
                p1.setDireccion("Calle Falsa 123");
                p1.setTelefono("3001112222");
                p1.setFechaNacimiento(new java.util.Date());

                Paciente p2 = new Paciente();
                p2.setNombre("Carlos");
                p2.setApellido("Ramírez");
                p2.setCorreo("carlos.ramirez@example.com");
                p2.setDireccion("Avenida Siempre Viva 742");
                p2.setTelefono("3003334444");
                p2.setFechaNacimiento(new java.util.Date());

                Paciente p3 = new Paciente();
                p3.setNombre("Lucía");
                p3.setApellido("Martínez");
                p3.setCorreo("lucia.martinez@example.com");
                p3.setDireccion("Carrera 10 #20-30");
                p3.setTelefono("3005556666");
                p3.setFechaNacimiento(new java.util.Date());

                pacienteRepository.saveAll(Arrays.asList(p1, p2, p3));
                System.out.println("✓ 3 Pacientes inicializados");
            }

            // 4. Crear solicitudes para cada paciente existente
            List<Paciente> pacientes = pacienteRepository.findAll();
            EstadoSolicitud estadoPendiente = estadoSolicitudRepository.findAll().get(0);
            List<TipoExamen> todosExamenes = tipoExamenRepository.findAll();

            if (!pacientes.isEmpty() && !todosExamenes.isEmpty()) {
                for (Paciente paciente : pacientes) {
                    // Crear una nueva solicitud para cada paciente
                    Solicitud solicitud = new Solicitud();
                    solicitud.setPaciente(paciente);
                    solicitud.setEstadoSolicitud(estadoPendiente);
                    solicitud.setUrlFotoOrden("http://ejemplo.com/orden_" + paciente.getId() + ".jpg");
                    Solicitud solicitudGuardada = solicitudRepository.save(solicitud);

                    // Asignar al menos 4 exámenes a la solicitud
                    List<ExamenSolicitud> examenesParaSolicitud = new ArrayList<>();
                    int examenesPorSolicitud = Math.min(4, todosExamenes.size());
                    
                    for (int i = 0; i < examenesPorSolicitud; i++) {
                        ExamenSolicitud examenSolicitud = new ExamenSolicitud();
                        examenSolicitud.setSolicitud(solicitudGuardada);
                        examenSolicitud.setTipoExamen(todosExamenes.get(i));
                        examenesParaSolicitud.add(examenSolicitud);
                    }

                    examenSolicitudRepository.saveAll(examenesParaSolicitud);
                    System.out.println("✓ Solicitud creada para paciente: " + paciente.getNombre() + " con " + examenesPorSolicitud + " exámenes");
                }
            }

            System.out.println("\n========================================");
            System.out.println("✓ Base de datos inicializada correctamente");
            System.out.println("========================================\n");
        };
    }
}