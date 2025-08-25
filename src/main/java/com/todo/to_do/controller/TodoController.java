package com.todo.to_do.controller;

import com.todo.to_do.model.Todo;
import com.todo.to_do.model.ListEntity;
import com.todo.to_do.repository.TodoRepository;
import com.todo.to_do.repository.ListRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoRepository todoRepo;
    private final ListRepository listRepo;

    public TodoController(TodoRepository todoRepo, ListRepository listRepo) {
        this.todoRepo = todoRepo;
        this.listRepo = listRepo;
    }

    @GetMapping
    public List<Todo> getAllTodos() {
        return todoRepo.findAll();
    }

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        ListEntity list = listRepo.findById(todo.getList().getId())
                .orElseThrow(() -> new RuntimeException("List not found"));

        todo.setList(list);

        if (todo.getTime() == null) {
            todo.setTime(LocalDate.now());
        }

        return todoRepo.save(todo);
    }
}
