package com.todo.to_do.controller;

import com.todo.to_do.model.ListEntity;
import com.todo.to_do.repository.ListRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lists")
public class ListController {

    private final ListRepository listRepo;

    public ListController(ListRepository listRepo) {
        this.listRepo = listRepo;
    }

    @GetMapping
    public List<ListEntity> getAllLists() {
        return listRepo.findAll();
    }

    @PostMapping
    public ListEntity createList(@RequestBody ListEntity list) {
        return listRepo.save(list);
    }
}
