package com.example.todo_clean_code.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_clean_code.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
