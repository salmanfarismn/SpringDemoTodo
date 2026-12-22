package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repositories.ITodoRepository;
import com.example.demo.schema.Todo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TodoService {

    // @Autowired
    private ITodoRepository todoRepository;

    public List<Todo> getAllTodos() {
        // Implement the logic to retrieve all todos from the repository
        return todoRepository.getAllTodos();
    }
}
