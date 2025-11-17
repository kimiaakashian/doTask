package com.example.dotask.useCase;

import com.example.dotask.domain.model.Task;
import com.example.dotask.domain.repository.TaskRepository;

public class AddTaskUseCase {
    private final TaskRepository repository;


    public AddTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(String id , String description){
        Task task = new Task(id , description);
        repository.save(task);
    }
}
