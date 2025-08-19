package com.alura.forumhub.model;
import com.alura.forumhub.dto.curso.RegistrarCursoDTO;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cursos")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private CategoriaCurso categoria;

    public Curso(RegistrarCursoDTO registrarCursoDTO){
        this.nome = registrarCursoDTO.nome();
        this.categoria = registrarCursoDTO.categoria();
    }
}