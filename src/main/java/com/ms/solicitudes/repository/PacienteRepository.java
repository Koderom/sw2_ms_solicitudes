package com.ms.solicitudes.repository;

import com.ms.solicitudes.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}