package com.alura.forumhub.service;

import com.alura.forumhub.dto.topico.AtualizarTopicoDTO;
import com.alura.forumhub.dto.topico.DetalhesTopicoDTO;
import com.alura.forumhub.dto.topico.RegistrarTopicoDTO;
import com.alura.forumhub.dto.topico.TopicoDTO;
import com.alura.forumhub.model.Autor;
import com.alura.forumhub.model.Curso;
import com.alura.forumhub.model.Topico;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.CursoRepository;
import com.alura.forumhub.repository.TopicoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TopicoService {

    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private TokenService tokenService;

    @Transactional
    public TopicoDTO registrarTopico(RegistrarTopicoDTO registrarTopicoDTO) {

        var authentication = SecurityContextHolder.getContext().getAuthentication();

        var usuarioLogado = (Usuario) authentication.getPrincipal();

        var autor = new Autor(usuarioLogado.getId(), usuarioLogado.getNome());

        var topico = new Topico(registrarTopicoDTO);
        Optional<Curso> curso = cursoRepository.findByNomeIgnoreCase(registrarTopicoDTO.nomeCurso());
        if(curso.isPresent()){
            var cursoEncontrado = curso.get();
            topico.setCurso(cursoEncontrado);
            topico.setAutor(autor);
            topicoRepository.save(topico);
            return new TopicoDTO(topico);
        } else {
            throw new RuntimeException("Curso não encontrado, insira um curso válido");
        }
    }

    public Page<TopicoDTO> listarTopicos(Pageable pageable) {
        return topicoRepository.findAll(pageable).map(TopicoDTO::new);
    }

    public DetalhesTopicoDTO detalharTopico(Long id) {
        var topico = topicoRepository.getReferenceById(id);
        return new DetalhesTopicoDTO(topico);
    }

    public DetalhesTopicoDTO atualizarTopico(Long id, AtualizarTopicoDTO atualizarTopicoDTO) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if(topico.isPresent()) {
            var topicoEncontrado = topico.get();
            topicoEncontrado.atualizarDados(atualizarTopicoDTO);
            topicoRepository.save(topicoEncontrado);
            return new DetalhesTopicoDTO(topicoEncontrado);
        } else {
            throw new RuntimeException("Topico não encontrado, insira um topico válido");
        }
    }

    public void deletarTopico(Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if(topico.isPresent()) topicoRepository.deleteById(id);
        else {
            throw new RuntimeException("Topico não encontrado, insira um topico válido");
        }
    }
}
