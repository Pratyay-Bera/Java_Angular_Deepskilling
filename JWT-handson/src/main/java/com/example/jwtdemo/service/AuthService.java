package com.example.jwtdemo.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    // DEMO ONLY — replace with a real UserDetailsService / DB lookup in production
    private final Map<String, String> users = Map.of(
            "admin", "admin123",
            "john", "john123"
    );

    public boolean isValidUser(String username, String password) {
        return password.equals(users.get(username));
    }
}
