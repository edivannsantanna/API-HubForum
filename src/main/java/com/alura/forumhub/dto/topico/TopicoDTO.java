package com.alura.forumhub.dto.topico;

import com.alura.forumhub.model.Topico;

import java.time.LocalDateTime;

public record TopicoDTO(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao) {
    public TopicoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getDataCriacao()
        );
    }
}
