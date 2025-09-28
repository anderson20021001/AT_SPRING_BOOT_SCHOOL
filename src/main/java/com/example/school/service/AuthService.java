package com.example.school.service;

import com.example.school.dto.AuthRequest;
import com.example.school.dto.AuthResponse;
import com.example.school.entity.Professor;
import com.example.school.repository.ProfessorRepository;
import com.example.school.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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

    public AuthResponse login(AuthRequest request) {
        // Autenticação
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // Busca professor pelo email
        Professor professor = professorRepository.findByEmail(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Professor não encontrado"));

        // Gera token JWT
        String token = jwtUtil.generateToken(professor);
        return new AuthResponse(token);
    }
}
