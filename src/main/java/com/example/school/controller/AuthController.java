package com.example.school.controller;

import com.example.school.dto.AuthRequest;
import com.example.school.dto.AuthResponse;
import com.example.school.entity.Professor;
import com.example.school.repository.ProfessorRepository;
import com.example.school.security.JwtUtil;
import com.example.school.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final ProfessorRepository professorRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService,
                          ProfessorRepository professorRepository,
                          PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.professorRepository = professorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        if (professorRepository.findByEmail(request.getUsername()).isPresent()) {
            return "❌ Professor já existe!";
        }

        Professor professor = new Professor();
        professor.setEmail(request.getUsername());
        professor.setSenha(passwordEncoder.encode(request.getPassword()));
        professor.setRole("ROLE_PROFESSOR");
        professorRepository.save(professor);

        return "✅ Professor registrado com sucesso!";
    }

    @GetMapping("/me")
    public String me(@AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return "❌ Nenhum professor autenticado ou token inválido!";
        }
        return "Professor " + userDetails.getUsername() + " está autenticado no sistema ✅";
    }
}
