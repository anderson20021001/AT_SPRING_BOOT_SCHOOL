package com.example.school.controller;

import com.example.school.entity.Disciplina;
import com.example.school.service.DisciplinaService;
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

class DisciplinaControllerTest {

    @Mock
    private DisciplinaService disciplinaService;

    @InjectMocks
    private DisciplinaController disciplinaController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCadastrarDisciplina() {
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Matemática");
        disciplina.setCodigo("MAT101");

        when(disciplinaService.salvar(any(Disciplina.class))).thenReturn(disciplina);

        ResponseEntity<Disciplina> response = disciplinaController.cadastrarDisciplina(disciplina);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Matemática", response.getBody().getNome());

        verify(disciplinaService, times(1)).salvar(disciplina);
    }

    @Test
    void testListarDisciplinas() {
        Disciplina d1 = new Disciplina();
        d1.setNome("Matemática");
        Disciplina d2 = new Disciplina();
        d2.setNome("Física");

        List<Disciplina> disciplinas = Arrays.asList(d1, d2);
        when(disciplinaService.listarTodos()).thenReturn(disciplinas);

        ResponseEntity<List<Disciplina>> response = disciplinaController.listarDisciplinas();

        assertNotNull(response);
        assertEquals(2, response.getBody().size());
        assertEquals("Matemática", response.getBody().get(0).getNome());
        assertEquals("Física", response.getBody().get(1).getNome());

        verify(disciplinaService, times(1)).listarTodos();
    }
}
