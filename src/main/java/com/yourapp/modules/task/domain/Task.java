package com.yourapp.modules.task.domain;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class Task {
    private UUID id;
    private UUID userId;
    private String title;
    private String kind;
    private Integer targetDurationMinutes;
    private String metadata; // JSON as string for simplicity in scaffold
    private Instant createdAt;
}
