package com.example.school.controller;

import com.example.school.entity.Aluno;
import com.example.school.service.AlunoService;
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

class AlunoControllerTest {

    @Mock
    private AlunoService alunoService;

    @InjectMocks
    private AlunoController alunoController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCadastrarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Anderson");
        aluno.setCpf("12345678900");
        aluno.setEmail("anderson@email.com");

        when(alunoService.salvar(any(Aluno.class))).thenReturn(aluno);

        ResponseEntity<Aluno> response = alunoController.cadastrarAluno(aluno);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Anderson", response.getBody().getNome());

        verify(alunoService, times(1)).salvar(aluno);
    }

    @Test
    void testListarAlunos() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Anderson");
        Aluno aluno2 = new Aluno();
        aluno2.setNome("Helena");

        List<Aluno> alunos = Arrays.asList(aluno1, aluno2);
        when(alunoService.listarTodos()).thenReturn(alunos);

        ResponseEntity<List<Aluno>> response = alunoController.listarAlunos();

        assertNotNull(response);
        assertEquals(2, response.getBody().size());
        assertEquals("Anderson", response.getBody().get(0).getNome());
        assertEquals("Helena", response.getBody().get(1).getNome());

        verify(alunoService, times(1)).listarTodos();
    }

    @Test
    void testBuscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Anderson");

        when(alunoService.buscarPorId(1L)).thenReturn(aluno);

        ResponseEntity<Aluno> response = alunoController.buscarAlunoPorId(1L);

        assertNotNull(response);
        assertEquals(1L, response.getBody().getId());
        assertEquals("Anderson", response.getBody().getNome());

        verify(alunoService, times(1)).buscarPorId(1L);
    }
}
