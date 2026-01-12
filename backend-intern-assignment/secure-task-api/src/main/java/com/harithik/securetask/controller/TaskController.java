package com.harithik.securetask.controller;

import com.harithik.securetask.model.Task;
import com.harithik.securetask.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "http://localhost:5174")
public class TaskController {

    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    // =========================
    // CREATE TASK
    // POST /tasks
    // =========================
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
        Task savedTask = repository.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    // =========================
    // READ ALL TASKS
    // GET /tasks
    // =========================
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        List<Task> tasks = repository.findAll();
        return ResponseEntity.ok(tasks);
    }

    // =========================
    // READ TASK BY ID
    // GET /tasks/{id}
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        Optional<Task> task = repository.findById(id);

        if (task.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + id);
        }

        return ResponseEntity.ok(task.get());
    }

    // =========================
    // UPDATE TASK
    // PUT /tasks/{id}
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task updatedTask
    ) {
        Optional<Task> existingTask = repository.findById(id);

        if (existingTask.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + id);
        }

        Task task = existingTask.get();
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());

        Task savedTask = repository.save(task);
        return ResponseEntity.ok(savedTask);
    }

    // =========================
    // DELETE TASK
    // DELETE /tasks/{id}
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        Optional<Task> task = repository.findById(id);

        if (task.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Task not found with id: " + id);
        }

        repository.deleteById(id);
        return ResponseEntity.ok("Task deleted successfully");
    }
}
