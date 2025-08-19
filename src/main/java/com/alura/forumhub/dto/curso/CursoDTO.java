package com.alura.forumhub.dto.curso;

import com.alura.forumhub.model.CategoriaCurso;
import com.alura.forumhub.model.Curso;

public record CursoDTO(
        long id,
        String nome,
        CategoriaCurso categoria) {
    public CursoDTO(Curso curso) {
        this(curso.getId(), curso.getNome(), curso.getCategoria());
    }
}
