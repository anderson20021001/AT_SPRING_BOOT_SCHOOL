package com.example.school.service;

import com.example.school.entity.Professor;
import com.example.school.repository.ProfessorRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final ProfessorRepository professorRepository;

    public CustomUserDetailsService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Professor professor = professorRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Professor não encontrado"));

        return new User(
                professor.getEmail(),
                professor.getSenha(), // já deve estar em BCrypt
                Collections.singletonList(new SimpleGrantedAuthority(professor.getRole()))
        );
    }
}
