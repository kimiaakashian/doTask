package com.example.dotask.useCase;

import com.example.dotask.domain.model.Task;
import com.example.dotask.domain.repository.TaskRepository;

import java.util.List;

public class GetTaskUseCase {

    private final TaskRepository repository;


    public GetTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> execute(){
        return repository.findAll();

    }
}
