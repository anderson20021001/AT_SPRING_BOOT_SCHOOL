package com.example.school.security;

import com.example.school.entity.Professor;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET_KEY = "minhaChaveSecreta123"; // trocar para algo seguro
    private final long EXPIRATION = 1000 * 60 * 60; // 1 hora

    public String generateToken(Professor professor) {
        return Jwts.builder()
                .setSubject(professor.getEmail())
                .claim("role", professor.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
}
