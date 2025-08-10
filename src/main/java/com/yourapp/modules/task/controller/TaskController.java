package com.yourapp.modules.task.controller;

import com.yourapp.modules.task.domain.Task;
import com.yourapp.modules.task.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task t) {
        Task created = taskService.createTask(t);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> byUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(taskService.findByUser(userId));
    }
}
