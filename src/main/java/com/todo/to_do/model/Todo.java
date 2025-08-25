package com.todo.to_do.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "todo")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "time", nullable = false)
    private LocalDate time;

    @ManyToOne
    @JoinColumn(name = "list_id", nullable = false)
    private ListEntity list;

    public Todo() {}

    public Todo(Long id, String name, LocalDate time, ListEntity list) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.list = list;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getTime() { return time; }
    public void setTime(LocalDate time) { this.time = time; }

    public ListEntity getList() { return list; }
    public void setList(ListEntity list) { this.list = list; }
}
