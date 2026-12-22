package com.example.demo.repositories;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
// import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.demo.schema.Todo;


@Repository
@Profile("prod")
public class InMemoryMapTodoRepository implements ITodoRepository {
    private Map<String, Todo> todos = new HashMap<>();

    public List<Todo> getAllTodos() {
        return new ArrayList<Todo>(todos.values());
    }

    public Todo save(Integer todoId, String todoContent) {
        Todo newTodo = new Todo(todoId, todoContent);
        todos.put(String.valueOf(todoId), newTodo);
        return newTodo;
    }
}
