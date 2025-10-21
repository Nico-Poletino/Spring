package com.example.school.controller;

import com.example.school.dto.CreateProfessorRequest;
import com.example.school.model.Profesor;
import com.example.school.service.ProfesorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {
    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @GetMapping
    public List<Profesor> listar() {
        return profesorService.listar();
    }

    @PostMapping
    public ResponseEntity<Profesor> crear(@RequestBody CreateProfessorRequest req) {
        Profesor creado = profesorService.crear(req);
        return ResponseEntity.created(URI.create("/api/profesores/" + creado.getId())).body(creado);
    }
}
