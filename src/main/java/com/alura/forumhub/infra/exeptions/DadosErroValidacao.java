package com.alura.forumhub.infra.exeptions;

import org.springframework.validation.FieldError;

public record DadosErroValidacao(
        String campo,
        String mensagem) {
    public DadosErroValidacao(FieldError erro) {
        this(erro.getField(), erro.getDefaultMessage());
    }
}
