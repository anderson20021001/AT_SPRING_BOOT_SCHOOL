package com.example.school.controller;

import com.example.school.entity.Nota;
import com.example.school.entity.Aluno;
import com.example.school.entity.Disciplina;
import com.example.school.repository.NotaRepository;
import com.example.school.repository.AlunoRepository;
import com.example.school.repository.DisciplinaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaController {

    private final NotaRepository notaRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public NotaController(NotaRepository notaRepository,
                          AlunoRepository alunoRepository,
                          DisciplinaRepository disciplinaRepository) {
        this.notaRepository = notaRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    /**
     * Lista todas as notas cadastradas
     */
    @GetMapping
    public ResponseEntity<List<Nota>> listarTodas() {
        return ResponseEntity.ok(notaRepository.findAll());
    }

    /**
     * Cadastra uma nova nota para um aluno em uma disciplina
     */
    @PostMapping
    public ResponseEntity<Nota> cadastrar(@RequestBody NotaRequest request) {
        Aluno aluno = alunoRepository.findById(request.getAlunoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado"));
        Disciplina disciplina = disciplinaRepository.findById(request.getDisciplinaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));

        Nota nota = new Nota();
        nota.setAluno(aluno);
        nota.setDisciplina(disciplina);
        nota.setValor(request.getValor());

        return ResponseEntity.status(HttpStatus.CREATED).body(notaRepository.save(nota));
    }

    /**
     * Busca uma nota pelo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Nota> buscarPorId(@PathVariable Long id) {
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nota não encontrada"));
        return ResponseEntity.ok(nota);
    }

    /**
     * Atualiza o valor de uma nota
     */
    @PutMapping("/{id}")
    public ResponseEntity<Nota> atualizar(@PathVariable Long id, @RequestBody NotaUpdateRequest request) {
        Nota existente = notaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nota não encontrada"));

        existente.setValor(request.getValor());
        return ResponseEntity.ok(notaRepository.save(existente));
    }

    /**
     * Remove uma nota pelo ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        Nota existente = notaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nota não encontrada"));

        notaRepository.delete(existente);
        return ResponseEntity.ok("Nota removida com sucesso!");
    }

    // DTOs internos (poderiam ficar em um pacote dto separado)
    public static class NotaRequest {
        private Long alunoId;
        private Long disciplinaId;
        private Double valor;

        public Long getAlunoId() { return alunoId; }
        public void setAlunoId(Long alunoId) { this.alunoId = alunoId; }

        public Long getDisciplinaId() { return disciplinaId; }
        public void setDisciplinaId(Long disciplinaId) { this.disciplinaId = disciplinaId; }

        public Double getValor() { return valor; }
        public void setValor(Double valor) { this.valor = valor; }
    }

    public static class NotaUpdateRequest {
        private Double valor;

        public Double getValor() { return valor; }
        public void setValor(Double valor) { this.valor = valor; }
    }
}
