package com.example.demo.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.dtos.CreateTodoDTO;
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

    public Todo createNewTodo(CreateTodoDTO createTodoDTO) {
        Integer newTodoId = 1;
        List<Todo> todos = todoRepository.getAllTodos();
        if(!todos.isEmpty()) {
            Todo lastTodo = todos.get(todos.size() - 1);
            newTodoId = lastTodo.getId() + 1;
        }

        Todo newTodo = todoRepository.save(newTodoId, createTodoDTO.getContent());
        return newTodo;
    }
}
