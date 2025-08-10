package com.yourapp.modules.task.repository;

import com.yourapp.modules.task.domain.Task;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Repository
public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(UUID id);
    List<Task> findByUserId(UUID userId);
}
