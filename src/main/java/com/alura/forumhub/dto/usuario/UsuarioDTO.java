package com.alura.forumhub.dto.usuario;

import com.alura.forumhub.model.Usuario;

public record UsuarioDTO(
        Long id,
        String nome
) {
    public UsuarioDTO(Usuario usuario) {
        this(usuario.getId(), usuario.getNome());
    }
}
