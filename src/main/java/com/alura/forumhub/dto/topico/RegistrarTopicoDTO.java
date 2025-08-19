package com.alura.forumhub.dto.topico;

import jakarta.validation.constraints.NotBlank;

public record RegistrarTopicoDTO(
        @NotBlank(message = "A mensagem não pode estar em branco")
        String mensagem,
        @NotBlank(message = "O nome do curso não pode estar em branco")
        String nomeCurso,
        @NotBlank(message = "O titulo não pode estar em branco")
        String titulo) {
}
