package com.yourapp.modules.auth.domain;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class User {
    private UUID id;
    private String email;
    private String passwordHash;
    private String fullName;
    private Instant createdAt;
}
