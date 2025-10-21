package com.example.school.repository;

import com.example.school.model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    boolean existsByEmail(String email);
}
