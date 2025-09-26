package com.example.school.dto;

public class LoginResponse {
    private String token;

    // Construtor com token
    public LoginResponse(String token) {
        this.token = token;
    }

    // Getter
    public String getToken() {
        return token;
    }
}
