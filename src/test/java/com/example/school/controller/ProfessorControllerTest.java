package com.example.school.controller;

import com.example.school.entity.Professor;
import com.example.school.service.ProfessorService;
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

class ProfessorControllerTest {

    @Mock
    private ProfessorService professorService;

    @InjectMocks
    private ProfessorController professorController;

    private Professor professor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        professor = new Professor();
        professor.setId(1L);
        professor.setNome("Professor Anderson");
    }

    @Test
    void testCadastrarProfessor() {
        when(professorService.salvar(any(Professor.class))).thenReturn(professor);

        ResponseEntity<Professor> response = professorController.cadastrarProfessor(professor);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Professor Anderson", response.getBody().getNome());
        verify(professorService, times(1)).salvar(professor);
    }

    @Test
    void testListarProfessores() {
        when(professorService.listarTodos()).thenReturn(Arrays.asList(professor));

        ResponseEntity<List<Professor>> response = professorController.listarProfessores();

        assertEquals(1, response.getBody().size());
        verify(professorService, times(1)).listarTodos();
    }
}
