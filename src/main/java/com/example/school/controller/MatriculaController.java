package com.example.school.controller;

import com.example.school.entity.Aluno;
import com.example.school.entity.Disciplina;
import com.example.school.entity.Matricula;
import com.example.school.repository.AlunoRepository;
import com.example.school.repository.DisciplinaRepository;
import com.example.school.repository.MatriculaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public MatriculaController(MatriculaRepository matriculaRepository,
                               AlunoRepository alunoRepository,
                               DisciplinaRepository disciplinaRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    /**
     * Lista todas as matrículas
     */
    @GetMapping
    public ResponseEntity<List<Matricula>> listarTodas() {
        return ResponseEntity.ok(matriculaRepository.findAll());
    }

    /**
     * Alocar um aluno em uma disciplina.
     * Espera JSON: { "alunoId": 1, "disciplinaId": 2 }
     */
    @PostMapping
    public ResponseEntity<Matricula> alocar(@RequestBody Map<String, Long> payload) {
        Long alunoId = payload.get("alunoId");
        Long disciplinaId = payload.get("disciplinaId");

        if (alunoId == null || disciplinaId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "alunoId e disciplinaId são obrigatórios");
        }

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado"));
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));

        // opcional: verificar matrícula já existente para evitar duplicidade
        boolean jaMatriculado = matriculaRepository.findByDisciplinaId(disciplinaId).stream()
                .anyMatch(m -> m.getAluno() != null && m.getAluno().getId().equals(alunoId));
        if (jaMatriculado) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Aluno já matriculado nessa disciplina");
        }

        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setDisciplina(disciplina);
        matricula.setNota(null); // sem nota inicialmente

        Matricula salvo = matriculaRepository.save(matricula);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    /**
     * Atribuir ou atualizar nota de uma matrícula.
     * Espera JSON: { "nota": 8.5 }
     */
    @PutMapping("/{id}/nota")
    public ResponseEntity<Matricula> atribuirNota(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        Double nota = body.get("nota");
        if (nota == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Campo 'nota' é obrigatório");
        }

        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

        matricula.setNota(nota);
        Matricula atualizado = matriculaRepository.save(matricula);
        return ResponseEntity.ok(atualizado);
    }

    /**
     * Lista alunos aprovados em uma determinada disciplina (nota >= 7)
     */
    @GetMapping("/disciplina/{disciplinaId}/aprovados")
    public ResponseEntity<List<Aluno>> listarAprovados(@PathVariable Long disciplinaId) {
        // valida disciplina
        disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));

        List<Aluno> aprovados = matriculaRepository.findByDisciplinaId(disciplinaId).stream()
                .filter(m -> m.getNota() != null && m.getNota() >= 7.0)
                .map(Matricula::getAluno)
                .collect(Collectors.toList());

        return ResponseEntity.ok(aprovados);
    }

    /**
     * Lista alunos reprovados em uma determinada disciplina (nota < 7)
     */
    @GetMapping("/disciplina/{disciplinaId}/reprovados")
    public ResponseEntity<List<Aluno>> listarReprovados(@PathVariable Long disciplinaId) {
        // valida disciplina
        disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));

        List<Aluno> reprovados = matriculaRepository.findByDisciplinaId(disciplinaId).stream()
                .filter(m -> m.getNota() != null && m.getNota() < 7.0)
                .map(Matricula::getAluno)
                .collect(Collectors.toList());

        return ResponseEntity.ok(reprovados);
    }
}
