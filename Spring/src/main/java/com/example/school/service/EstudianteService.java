package com.example.school.service;

import com.example.school.dto.CreateStudentRequest;
import com.example.school.model.Curso;
import com.example.school.model.Estudiante;
import com.example.school.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EstudianteService {
    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    public Estudiante crear(CreateStudentRequest req) {
        if (estudianteRepository.existsByMatricula(req.getMatricula())) {
            throw new IllegalArgumentException("La matrícula ya está registrada");
        }
        Estudiante e = new Estudiante(req.getNombre(), req.getMatricula());
        return estudianteRepository.save(e);
    }

    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
    }

    public Set<Curso> cursosDeEstudiante(Long estudianteId) {
        Estudiante e = obtenerPorId(estudianteId);
        return e.getCursos();
    }
}
