package com.example.school.service;

import com.example.school.entity.Aluno;
import com.example.school.repository.AlunoRepository;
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

class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @InjectMocks
    private AlunoService alunoService;

    private Aluno aluno;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Anderson");
    }

    @Test
    void testSalvar() {
        when(alunoRepository.save(aluno)).thenReturn(aluno);

        Aluno saved = alunoService.salvar(aluno);

        assertNotNull(saved);
        assertEquals("Anderson", saved.getNome());
        verify(alunoRepository, times(1)).save(aluno);
    }

    @Test
    void testListarTodos() {
        when(alunoRepository.findAll()).thenReturn(Arrays.asList(aluno));

        List<Aluno> list = alunoService.listarTodos();

        assertEquals(1, list.size());
        verify(alunoRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId() {
        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));

        Aluno found = alunoService.buscarPorId(1L);

        assertNotNull(found);
        assertEquals(1L, found.getId());
        verify(alunoRepository, times(1)).findById(1L);
    }

    @Test
    void testDeletar() {
        doNothing().when(alunoRepository).deleteById(1L);

        alunoService.deletar(1L);

        verify(alunoRepository, times(1)).deleteById(1L);
    }
}
