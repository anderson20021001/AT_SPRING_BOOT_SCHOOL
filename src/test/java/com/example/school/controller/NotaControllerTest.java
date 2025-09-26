package com.example.school.controller;

import com.example.school.entity.Matricula;
import com.example.school.service.NotaService;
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

class NotaControllerTest {

    @Mock
    private NotaService notaService;

    @InjectMocks
    private NotaController notaController;

    private Matricula matricula;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        matricula = new Matricula();
        matricula.setId(1L);
        matricula.setNota(8.0);
    }

    @Test
    void testAtribuirNota() {
        when(notaService.atribuirNota(any(Matricula.class), eq(9.0))).thenReturn(matricula);

        ResponseEntity<Matricula> response = notaController.atribuirNota(matricula, 9.0);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        verify(notaService, times(1)).atribuirNota(matricula, 9.0);
    }

    @Test
    void testListarAprovadosPorDisciplina() {
        when(notaService.listarAprovadosPorDisciplina(1L)).thenReturn(Arrays.asList(matricula));

        ResponseEntity<List<Matricula>> response = notaController.listarAprovados(1L);

        assertEquals(1, response.getBody().size());
        verify(notaService, times(1)).listarAprovadosPorDisciplina(1L);
    }

    @Test
    void testListarReprovadosPorDisciplina() {
        when(notaService.listarReprovadosPorDisciplina(1L)).thenReturn(Arrays.asList());

        ResponseEntity<List<Matricula>> response = notaController.listarReprovados(1L);

        assertEquals(0, response.getBody().size());
        verify(notaService, times(1)).listarReprovadosPorDisciplina(1L);
    }
}
