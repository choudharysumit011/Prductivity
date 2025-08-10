package com.yourapp.modules.task.service;

import com.yourapp.modules.task.domain.Task;
import com.yourapp.modules.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public Task createTask(Task t) {
        Task toSave = Task.builder()
                .id(UUID.randomUUID())
                .userId(t.getUserId())
                .title(t.getTitle())
                .kind(t.getKind())
                .targetDurationMinutes(t.getTargetDurationMinutes())
                .metadata(t.getMetadata())
                .createdAt(Instant.now())
                .build();
        return taskRepository.save(toSave);
    }

    public List<Task> findByUser(UUID userId) {
        return taskRepository.findByUserId(userId);
    }
}
