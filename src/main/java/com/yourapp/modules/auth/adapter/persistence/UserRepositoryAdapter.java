package com.yourapp.modules.auth.adapter.persistence;

import com.yourapp.modules.auth.domain.User;
import com.yourapp.modules.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {
    private final SpringUserRepository springUserRepository;

    @Override
    public User save(User user) {
        UserJpa e = UserJpa.builder()
                .id(user.getId())
                .email(user.getEmail())
                .passwordHash(user.getPasswordHash())
                .fullName(user.getFullName())
                .createdAt(user.getCreatedAt())
                .build();
        UserJpa saved = springUserRepository.save(e);
        return User.builder()
                .id(saved.getId())
                .email(saved.getEmail())
                .passwordHash(saved.getPasswordHash())
                .fullName(saved.getFullName())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    public Optional<User> findById(UUID id) {
        return springUserRepository.findById(id).map(e ->
                User.builder()
                        .id(e.getId())
                        .email(e.getEmail())
                        .passwordHash(e.getPasswordHash())
                        .fullName(e.getFullName())
                        .createdAt(e.getCreatedAt())
                        .build()
        );
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return springUserRepository.findByEmail(email).map(e ->
                User.builder()
                        .id(e.getId())
                        .email(e.getEmail())
                        .passwordHash(e.getPasswordHash())
                        .fullName(e.getFullName())
                        .createdAt(e.getCreatedAt())
                        .build()
        );
    }
}
