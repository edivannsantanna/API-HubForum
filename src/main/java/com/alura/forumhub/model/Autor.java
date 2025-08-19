package com.alura.forumhub.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
public class Autor {
    private long autorId;
    private String autorNome;

    public Autor(long autorId, String autorNome) {
        this.autorId = autorId;
        this.autorNome = autorNome;
    }
}
