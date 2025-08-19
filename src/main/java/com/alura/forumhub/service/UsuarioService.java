package com.alura.forumhub.service;

import com.alura.forumhub.dto.usuario.RegistrarUsuarioDTO;
import com.alura.forumhub.dto.usuario.UsuarioDTO;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioDTO registrarUsuario(RegistrarUsuarioDTO registrarUsuarioDTO) {
        var usuario = new Usuario(registrarUsuarioDTO);
        usuario.setSenha(passwordEncoder.encode(registrarUsuarioDTO.senha()));
        usuarioRepository.save(usuario);
        return new UsuarioDTO(usuario);
    }
}
