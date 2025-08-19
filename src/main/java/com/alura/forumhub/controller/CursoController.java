package com.alura.forumhub.controller;

import com.alura.forumhub.dto.curso.CursoDTO;
import com.alura.forumhub.dto.curso.RegistrarCursoDTO;
import com.alura.forumhub.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public ResponseEntity registrarCurso(@RequestBody @Valid RegistrarCursoDTO RegistrarCursoDTO, UriComponentsBuilder uriBuilder) {
        var cursoCriado = cursoService.registrarCurso(RegistrarCursoDTO);
        var uri = uriBuilder.path("/cursos/{id}").buildAndExpand(cursoCriado.id()).toUri();
        return ResponseEntity.created(uri).body(cursoCriado);
    }

    @GetMapping
    public ResponseEntity<List<CursoDTO>> listarCursos() {
        var cursos = cursoService.listarCursos();
        return ResponseEntity.ok(cursos);
    }
}
