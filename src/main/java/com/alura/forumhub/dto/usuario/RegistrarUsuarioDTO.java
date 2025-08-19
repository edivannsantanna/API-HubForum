package com.alura.forumhub.dto.usuario;

import jakarta.validation.constraints.NotBlank;

public record RegistrarUsuarioDTO(
        @NotBlank(message = "O nome é obrigatório")
        String nome,
        @NotBlank(message = "O email é obrigatório")
        String email,
        @NotBlank(message = "A senha é obrigatória")
        String senha
) {
}
