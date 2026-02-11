package com.myproject.myapp.controller;

import com.myproject.myapp.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private List<Task> tasks = new ArrayList<>(Arrays.asList(
        new Task(1L, "Complete project", "Finish the REST API project", false, "HIGH", "2026-02-15"),
        new Task(2L, "Review code", "Code review for the team", false, "MEDIUM", "2026-02-10"),
        new Task(3L, "Fix bugs", "Fix reported bugs in the system", true, "HIGH", "2026-02-05"),
        new Task(4L, "Write documentation", "Document the API endpoints", false, "LOW", "2026-02-20"),
        new Task(5L, "Test endpoints", "Test all API endpoints", false, "MEDIUM", "2026-02-12")
    ));

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        Optional<Task> task = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        return task.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTasksByStatus(@RequestParam Boolean completed) {
        List<Task> results = tasks.stream()
            .filter(t -> t.isCompleted() == completed)
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable String priority) {
        List<Task> results = tasks.stream()
            .filter(t -> t.getPriority().equalsIgnoreCase(priority))
            .toList();
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        if (tasks.isEmpty()) {
            task.setTaskId(1L);
        } else {
            Long maxId = tasks.stream().mapToLong(Task::getTaskId).max().orElse(0L);
            task.setTaskId(maxId + 1);
        }
        tasks.add(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task taskDetails) {
        Optional<Task> taskOpt = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setTitle(taskDetails.getTitle());
            task.setDescription(taskDetails.getDescription());
            task.setCompleted(taskDetails.isCompleted());
            task.setPriority(taskDetails.getPriority());
            task.setDueDate(taskDetails.getDueDate());
            return ResponseEntity.ok(task);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markTaskAsCompleted(@PathVariable Long taskId) {
        Optional<Task> taskOpt = tasks.stream().filter(t -> t.getTaskId().equals(taskId)).findFirst();
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setCompleted(true);
            return ResponseEntity.ok(task);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        boolean removed = tasks.removeIf(t -> t.getTaskId().equals(taskId));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
