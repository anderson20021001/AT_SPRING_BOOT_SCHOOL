package com.example.school.controller;

import com.example.school.entity.Disciplina;
import com.example.school.dto.DisciplinaDTO;
import com.example.school.entity.Professor;
import com.example.school.service.DisciplinaService;
import com.example.school.service.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;
    private final ProfessorService professorService;

    public DisciplinaController(DisciplinaService disciplinaService, ProfessorService professorService) {
        this.disciplinaService = disciplinaService;
        this.professorService = professorService;
    }

    @GetMapping
    public List<Disciplina> listar() {
        return disciplinaService.listarTodos();
    }

    @GetMapping("/{id}")
    public Disciplina buscarPorId(@PathVariable Long id) {
        return disciplinaService.buscarPorId(id);
    }

    @PostMapping
    public Disciplina salvar(@RequestBody DisciplinaDTO dto) {
        Disciplina disciplina = new Disciplina();
        disciplina.setNome(dto.getNome());
        disciplina.setCodigo(dto.getCodigo());

        if (dto.getProfessorId() != null) {
            Professor professor = professorService.buscarPorId(dto.getProfessorId());
            disciplina.setProfessor(professor);
        }

        return disciplinaService.salvarEntidade(disciplina);
    }

    @PutMapping("/{id}")
    public Disciplina atualizar(@PathVariable Long id, @RequestBody DisciplinaDTO dto) {
        Disciplina existente = disciplinaService.buscarPorId(id);
        existente.setNome(dto.getNome());
        existente.setCodigo(dto.getCodigo());

        if (dto.getProfessorId() != null) {
            Professor professor = professorService.buscarPorId(dto.getProfessorId());
            existente.setProfessor(professor);
        }

        return disciplinaService.salvarEntidade(existente);
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        disciplinaService.deletar(id);
        return "Disciplina removida com sucesso!";
    }
}
