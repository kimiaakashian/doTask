package com.example.dotask.domain.model;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Task {
    private String id;
    private String description;
    private boolean completed;

    public void markAsCompleted(){
        this.completed=true;
    }
}
