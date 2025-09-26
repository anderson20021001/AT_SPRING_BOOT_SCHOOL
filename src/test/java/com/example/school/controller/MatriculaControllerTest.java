package com.example.school.controller;

import com.example.school.entity.Matricula;
import com.example.school.entity.Aluno;
import com.example.school.entity.Disciplina;
import com.example.school.service.MatriculaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatriculaControllerTest {

    @Mock
    private MatriculaService matriculaService;

    @InjectMocks
    private MatriculaController matriculaController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCadastrarMatricula() {
        Aluno aluno = new Aluno();
        aluno.setNome("Anderson");
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Matemática");

        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setDisciplina(disciplina);
        matricula.setNota(8.0);

        when(matriculaService.salvar(any(Matricula.class))).thenReturn(matricula);

        ResponseEntity<Matricula> response = matriculaController.cadastrarMatricula(matricula);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Anderson", response.getBody().getAluno().getNome());
        assertEquals("Matemática", response.getBody().getDisciplina().getNome());

        verify(matriculaService, times(1)).salvar(matricula);
    }

    @Test
    void testListarMatriculas() {
        Matricula m1 = new Matricula();
        m1.setNota(7.5);
        Matricula m2 = new Matricula();
        m2.setNota(9.0);

        List<Matricula> matriculas = Arrays.asList(m1, m2);
        when(matriculaService.listarTodos()).thenReturn(matriculas);

        ResponseEntity<List<Matricula>> response = matriculaController.listarMatriculas();

        assertNotNull(response);
        assertEquals(2, response.getBody().size());
        assertEquals(7.5, response.getBody().get(0).getNota());
        assertEquals(9.0, response.getBody().get(1).getNota());

        verify(matriculaService, times(1)).listarTodos();
    }
}
