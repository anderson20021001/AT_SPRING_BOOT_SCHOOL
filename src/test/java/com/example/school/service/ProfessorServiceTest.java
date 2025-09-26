package com.example.school.service;

import com.example.school.entity.Professor;
import com.example.school.repository.ProfessorRepository;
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

class ProfessorServiceTest {

    @Mock
    private ProfessorRepository professorRepository;

    @InjectMocks
    private ProfessorService professorService;

    private Professor professor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        professor = new Professor();
        professor.setId(1L);
        professor.setNome("Professor Anderson");
    }

    @Test
    void testSalvar() {
        when(professorRepository.save(professor)).thenReturn(professor);

        Professor saved = professorService.salvar(professor);

        assertNotNull(saved);
        assertEquals("Professor Anderson", saved.getNome());
        verify(professorRepository, times(1)).save(professor);
    }

    @Test
    void testListarTodos() {
        when(professorRepository.findAll()).thenReturn(Arrays.asList(professor));

        List<Professor> list = professorService.listarTodos();

        assertEquals(1, list.size());
        verify(professorRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId() {
        when(professorRepository.findById(1L)).thenReturn(Optional.of(professor));

        Professor found = professorService.buscarPorId(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
        verify(professorRepository, times(1)).findById(1L);
    }

    @Test
    void testDeletar() {
        doNothing().when(professorRepository).deleteById(1L);

        professorService.deletar(1L);

        verify(professorRepository, times(1)).deleteById(1L);
    }
}
