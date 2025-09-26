package com.example.school.service;

import com.example.school.entity.Disciplina;
import com.example.school.repository.DisciplinaRepository;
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

class DisciplinaServiceTest {

    @Mock
    private DisciplinaRepository disciplinaRepository;

    @InjectMocks
    private DisciplinaService disciplinaService;

    private Disciplina disciplina;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        disciplina = new Disciplina();
        disciplina.setId(1L);
        disciplina.setNome("Matemática");
    }

    @Test
    void testSalvar() {
        when(disciplinaRepository.save(disciplina)).thenReturn(disciplina);

        Disciplina saved = disciplinaService.salvar(disciplina);

        assertNotNull(saved);
        assertEquals("Matemática", saved.getNome());
        verify(disciplinaRepository, times(1)).save(disciplina);
    }

    @Test
    void testListarTodos() {
        when(disciplinaRepository.findAll()).thenReturn(Arrays.asList(disciplina));

        List<Disciplina> list = disciplinaService.listarTodos();

        assertEquals(1, list.size());
        verify(disciplinaRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId() {
        when(disciplinaRepository.findById(1L)).thenReturn(Optional.of(disciplina));

        Disciplina found = disciplinaService.buscarPorId(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
        verify(disciplinaRepository, times(1)).findById(1L);
    }

    @Test
    void testDeletar() {
        doNothing().when(disciplinaRepository).deleteById(1L);

        disciplinaService.deletar(1L);

        verify(disciplinaRepository, times(1)).deleteById(1L);
    }
}
