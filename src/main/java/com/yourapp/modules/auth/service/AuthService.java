package com.yourapp.modules.auth.service;

import com.yourapp.modules.auth.domain.User;
import com.yourapp.modules.auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String email, String password, String fullName) {
        userRepository.findByEmail(email).ifPresent(u -> { throw new IllegalArgumentException("Email already in use"); });
        User u = User.builder()
                .id(UUID.randomUUID())
                .email(email)
                .passwordHash(passwordEncoder.encode(password))
                .fullName(fullName)
                .createdAt(Instant.now())
                .build();
        return userRepository.save(u);
    }
}
