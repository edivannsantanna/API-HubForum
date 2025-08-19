package com.alura.forumhub.controller;

import com.alura.forumhub.dto.usuario.RegistrarUsuarioDTO;
import com.alura.forumhub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity registrarUsuario(@RequestBody @Valid RegistrarUsuarioDTO registrarUsuarioDTO, UriComponentsBuilder uriBuilder) {
        var usuarioCriado = usuarioService.registrarUsuario(registrarUsuarioDTO);
        var uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuarioCriado.id()).toUri();
        return ResponseEntity.created(uri).body(usuarioCriado);
    }

}
