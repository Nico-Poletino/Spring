package com.example.school.controller;

import com.example.school.dto.AssignStudentsRequest;
import com.example.school.dto.CreateCourseRequest;
import com.example.school.model.Curso;
import com.example.school.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Curso> listar() {
        return cursoService.listar();
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody CreateCourseRequest req) {
        Curso creado = cursoService.crear(req);
        return ResponseEntity.created(URI.create("/api/cursos/" + creado.getId())).body(creado);
    }

    @PostMapping("/{id}/estudiantes")
    public Curso asignarEstudiantes(@PathVariable Long id, @RequestBody AssignStudentsRequest req) {
        return cursoService.asignarEstudiantes(id, req);
    }
}
