package com.example.todolist_api;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequest {
    private String description;
    private LocalDate dueDate;
}
