package com.example.demo.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;

import com.example.demo.schema.Todo;

public interface ITodoRepository {
    List<Todo> getAllTodos();
}
