package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Schema.Todo;
import com.example.demo.repositories.TodoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TodoService {
    private TodoRepository todoRepository;

    public List<Todo> getAllTodos() {
        // Implement the logic to retrieve all todos from the repository
        return todoRepository.getAllTodos();
    }
}
