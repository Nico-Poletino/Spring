package com.example.school.service;

import com.example.school.dto.CreateProfessorRequest;
import com.example.school.model.Profesor;
import com.example.school.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfesorService {
    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public List<Profesor> listar() {
        return profesorRepository.findAll();
    }

    public Profesor crear(CreateProfessorRequest req) {
        if (profesorRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }
        Profesor p = new Profesor(req.getNombre(), req.getEmail());
        return profesorRepository.save(p);
    }

    public Profesor obtenerPorId(Long id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Profesor no encontrado"));
    }
}
