package com.example.school.service;

import com.example.school.dto.AssignStudentsRequest;
import com.example.school.dto.CreateCourseRequest;
import com.example.school.model.Curso;
import com.example.school.model.Estudiante;
import com.example.school.model.Profesor;
import com.example.school.repository.CursoRepository;
import com.example.school.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CursoService {
    private final CursoRepository cursoRepository;
    private final EstudianteRepository estudianteRepository;
    private final ProfesorService profesorService;

    public CursoService(CursoRepository cursoRepository, EstudianteRepository estudianteRepository, ProfesorService profesorService) {
        this.cursoRepository = cursoRepository;
        this.estudianteRepository = estudianteRepository;
        this.profesorService = profesorService;
    }

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    @Transactional
    public Curso crear(CreateCourseRequest req) {
        if (cursoRepository.existsByNombre(req.getNombre())) {
            throw new IllegalArgumentException("El curso ya existe");
        }
        Profesor profesor = profesorService.obtenerPorId(req.getProfesorId());
        Curso c = new Curso(req.getNombre(), profesor);
        return cursoRepository.save(c);
    }

    @Transactional
    public Curso asignarEstudiantes(Long cursoId, AssignStudentsRequest req) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
        Set<Estudiante> nuevos = new HashSet<>(estudianteRepository.findAllById(req.getStudentIds()));
        curso.getEstudiantes().addAll(nuevos);
        for (Estudiante e : nuevos) {
            e.getCursos().add(curso);
        }
        return curso;
    }
}
