package com.alura.forumhub.controller;

import com.alura.forumhub.dto.topico.AtualizarTopicoDTO;
import com.alura.forumhub.dto.topico.RegistrarTopicoDTO;
import com.alura.forumhub.dto.topico.TopicoDTO;
import com.alura.forumhub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity registrarTopico(@RequestBody @Valid RegistrarTopicoDTO registrarTopicoDTO, UriComponentsBuilder uriBuilder) {
        var topicoCriado = topicoService.registrarTopico(registrarTopicoDTO);
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topicoCriado.id()).toUri();
        return ResponseEntity.created(uri).body(topicoCriado);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoDTO>> listarTopicos(@PageableDefault(size = 10, sort = {"dataCriacao"}, direction = Sort.Direction.ASC) Pageable pageable) {
        var topicos = topicoService.listarTopicos(pageable);
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalharTopico(@PathVariable Long id) {
        var topicoDetalhado = topicoService.detalharTopico(id);
        return ResponseEntity.ok(topicoDetalhado);
    }

    @PutMapping("/{id}")
    public ResponseEntity atualizarTopico(@PathVariable Long id, @RequestBody AtualizarTopicoDTO atualizarTopicoDTO) {
        var topicoDetalhado = topicoService.atualizarTopico(id, atualizarTopicoDTO);
        return ResponseEntity.ok(topicoDetalhado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletarTopico(@PathVariable Long id) {
        topicoService.deletarTopico(id);
        return ResponseEntity.noContent().build();
    }

}