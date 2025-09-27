package com.example.todo_clean_code.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo_clean_code.model.Task;
import com.example.todo_clean_code.repository.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public List<Task> findAll() {
        return repository.findAll();
    }

    public Task findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task save(Task request) {
        return repository.save(request);
    }

    public Task update(Long id, Task request) {
        Task taskDB = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        taskDB.setDescription(request.getDescription());
        taskDB.setCompleted(request.isCompleted());
        return repository.save(taskDB);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
