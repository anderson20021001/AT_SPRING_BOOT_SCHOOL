package com.example.school.service;

import com.example.school.dto.LoginRequest;
import com.example.school.dto.LoginResponse;
import com.example.school.entity.Professor;
import com.example.school.repository.ProfessorRepository;
import com.example.school.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final ProfessorRepository professorRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil,
                       ProfessorRepository professorRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.professorRepository = professorRepository;
    }

    /**
     * Autentica o professor e retorna o token JWT
     */
    public LoginResponse login(LoginRequest request) {
        // Autenticação
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // Verifica se o professor existe
        Professor professor = professorRepository.findAll().stream()
                .filter(p -> p.getEmail().equals(request.getUsername()))
                .findFirst()
                .orElseThrow(() -> new UsernameNotFoundException("Professor não encontrado"));

        // Gera token JWT
        String token = jwtUtil.generateToken(professor.getEmail());

        return new LoginResponse(token);
    }
}
