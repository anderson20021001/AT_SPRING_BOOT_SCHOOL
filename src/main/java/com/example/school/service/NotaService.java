package com.example.school.service;

import com.example.school.entity.Matricula;
import com.example.school.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotaService {

    private final MatriculaRepository matriculaRepository;

    public NotaService(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    public Matricula atribuirNota(Matricula matricula, Double nota) {
        matricula.setNota(nota);
        return matriculaRepository.save(matricula);
    }

    public List<Matricula> listarAprovadosPorDisciplina(Long disciplinaId) {
        return matriculaRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .filter(m -> m.getNota() != null && m.getNota() >= 7)
                .collect(Collectors.toList());
    }

    public List<Matricula> listarReprovadosPorDisciplina(Long disciplinaId) {
        return matriculaRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .filter(m -> m.getNota() != null && m.getNota() < 7)
                .collect(Collectors.toList());
    }
}
