package com.example.school.repository;

import com.example.school.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    // Lista todas as matrículas de uma determinada disciplina
    List<Matricula> findByDisciplinaId(Long disciplinaId);

    // Lista todas as matrículas de um determinado aluno
    List<Matricula> findByAlunoId(Long alunoId);
}
