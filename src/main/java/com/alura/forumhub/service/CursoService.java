package com.alura.forumhub.service;

import com.alura.forumhub.dto.curso.CursoDTO;
import com.alura.forumhub.dto.curso.RegistrarCursoDTO;
import com.alura.forumhub.model.Curso;
import com.alura.forumhub.repository.CursoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    @Transactional
    public CursoDTO registrarCurso(RegistrarCursoDTO RegistrarCursoDTO) {
        Curso curso = new Curso(RegistrarCursoDTO);
        cursoRepository.save(curso);
        return new CursoDTO(curso);
    }

    public List<CursoDTO> listarCursos() {
        return cursoRepository.findAll().stream().map(CursoDTO::new).toList();
    }
}
