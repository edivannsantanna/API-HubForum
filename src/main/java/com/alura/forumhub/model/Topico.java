package com.alura.forumhub.model;

import com.alura.forumhub.dto.topico.AtualizarTopicoDTO;
import com.alura.forumhub.dto.topico.RegistrarTopicoDTO;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;
    private String mensagem;
    private LocalDateTime dataCriacao;
    @Enumerated(EnumType.STRING)
    private CategoriaStatus status = CategoriaStatus.NAO_RESPONDIDO;
    @Embedded
    private Autor autor;


    @ManyToOne
    private Curso curso;

    //@OneToMany(mappedBy = "topico", cascade = CascadeType.ALL)
    //private List<Resposta> respostas;

    public Topico(RegistrarTopicoDTO registrarTopicoDTO) {
        this.titulo = registrarTopicoDTO.titulo();
        this.mensagem = registrarTopicoDTO.mensagem();
        this.dataCriacao = LocalDateTime.now();
    }

    public void atualizarDados(AtualizarTopicoDTO atualizarTopicoDTO) {
        if(atualizarTopicoDTO.mensagem() != null){
            this.mensagem = atualizarTopicoDTO.mensagem();
        }
        if(atualizarTopicoDTO.titulo() != null){
            this.titulo = atualizarTopicoDTO.titulo();
        }
    }
}
