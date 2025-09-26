package com.example.school.service;

import com.example.school.entity.Aluno;
import com.example.school.entity.Disciplina;
import com.example.school.entity.Matricula;
import com.example.school.repository.MatriculaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatriculaServiceTest {

    @Mock
    private MatriculaRepository matriculaRepository;

    @InjectMocks
    private MatriculaService matriculaService;

    private Matricula matricula;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Anderson");

        Disciplina disciplina = new Disciplina();
        disciplina.setId(1L);
        disciplina.setNome("Matemática");

        matricula = new Matricula();
        matricula.setId(1L);
        matricula.setAluno(aluno);
        matricula.setDisciplina(disciplina);
        matricula.setNota(8.0);
    }

    @Test
    void testSalvar() {
        when(matriculaRepository.save(matricula)).thenReturn(matricula);

        Matricula saved = matriculaService.salvar(matricula);

        assertNotNull(saved);
        assertEquals(8.0, saved.getNota());
        verify(matriculaRepository, times(1)).save(matricula);
    }

    @Test
    void testListarTodos() {
        when(matriculaRepository.findAll()).thenReturn(Arrays.asList(matricula));

        List<Matricula> list = matriculaService.listarTodos();

        assertEquals(1, list.size());
        verify(matriculaRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId() {
        when(matriculaRepository.findById(1L)).thenReturn(Optional.of(matricula));

        Matricula found = matriculaService.buscarPorId(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
        verify(matriculaRepository, times(1)).findById(1L);
    }

    @Test
    void testDeletar() {
        doNothing().when(matriculaRepository).deleteById(1L);

        matriculaService.deletar(1L);

        verify(matriculaRepository, times(1)).deleteById(1L);
    }

    @Test
    void testListarPorDisciplina() {
        when(matriculaRepository.findByDisciplinaId(1L)).thenReturn(Arrays.asList(matricula));

        List<Matricula> list = matriculaService.listarPorDisciplina(1L);

        assertEquals(1, list.size());
        verify(matriculaRepository, times(1)).findByDisciplinaId(1L);
    }

    @Test
    void testListarPorAluno() {
        when(matriculaRepository.findByAlunoId(1L)).thenReturn(Arrays.asList(matricula));

        List<Matricula> list = matriculaService.listarPorAluno(1L);

        assertEquals(1, list.size());
        verify(matriculaRepository, times(1)).findByAlunoId(1L);
    }
}
