package com.example.school.controller;

import com.example.school.dto.CreateStudentRequest;
import com.example.school.model.Curso;
import com.example.school.model.Estudiante;
import com.example.school.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<Estudiante> listar() {
        return estudianteService.listar();
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody CreateStudentRequest req) {
        Estudiante creado = estudianteService.crear(req);
        return ResponseEntity.created(URI.create("/api/estudiantes/" + creado.getId())).body(creado);
    }

    @GetMapping("/{id}/cursos")
    public Set<Curso> cursos(@PathVariable Long id) {
        return estudianteService.cursosDeEstudiante(id);
    }
}
