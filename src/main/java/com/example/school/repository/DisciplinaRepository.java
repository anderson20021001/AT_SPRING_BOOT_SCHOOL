package com.example.school.repository;

import com.example.school.entity.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    // métodos personalizados podem ser adicionados aqui
}
