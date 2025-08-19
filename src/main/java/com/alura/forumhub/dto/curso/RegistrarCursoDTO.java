package com.alura.forumhub.dto.curso;

import com.alura.forumhub.model.CategoriaCurso;
import com.alura.forumhub.model.Curso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistrarCursoDTO(
        @NotBlank(message = "O nome do curso não pode estar em branco")
        String nome,
        @NotNull(message = "A categoria do curso não pode estar em branco")
        CategoriaCurso categoria
) {
    public RegistrarCursoDTO(Curso curso) {
        this(curso.getNome(), curso.getCategoria());
    }
}
