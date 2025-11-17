package com.example.dotask.domain.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Builder
@NoArgsConstructor
public class Task {
    private String id;
    private String description;
    private boolean completed;

    public void markAsCompleted(){
        this.completed=true;
    }

    public Task(String description, String id) {
        this.description = description;
        this.id = id;
    }
}
