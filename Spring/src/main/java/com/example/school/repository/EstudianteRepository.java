package com.example.school.repository;

import com.example.school.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByMatricula(String matricula);
}
