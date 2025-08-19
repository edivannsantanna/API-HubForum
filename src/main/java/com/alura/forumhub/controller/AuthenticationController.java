package com.alura.forumhub.controller;

import com.alura.forumhub.dto.authentication.AutenticacaoDTO;
import com.alura.forumhub.dto.authentication.TokenDTO;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid AutenticacaoDTO autenticacaoDTO) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(autenticacaoDTO.email(), autenticacaoDTO.senha());
        var authentication =  authenticationManager.authenticate(authenticationToken);
        var tokenJWT = new TokenDTO(tokenService.gerarToken((Usuario) authentication.getPrincipal()));

        return ResponseEntity.ok(tokenJWT);
    }
}
