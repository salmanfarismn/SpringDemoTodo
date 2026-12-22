package com.example.demo.repositories;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.demo.schema.Todo;

@Repository
@Profile("dev")
public class InMemoryTodoRepository implements ITodoRepository {
    private List<Todo> todos = new ArrayList<>(
        Arrays.asList(
            new Todo(1, "Learn Spring Boot"),
            new Todo(2, "Build a REST API"),
            new Todo(3, "Write unit tests")
        )
    );

    public List<Todo> getAllTodos() {
        return todos;
    }

    public Todo save(Integer todoId, String todoContent) {
        Todo newTodo = new Todo(todoId, todoContent);
        todos.add(newTodo);
        return newTodo;
    }
}
