package com.example.dotask.useCase;

import com.example.dotask.domain.model.Task;
import com.example.dotask.domain.repository.TaskRepository;

public class RemoveTaskUseCase {
  private final TaskRepository repository;

    public RemoveTaskUseCase(TaskRepository repository) {
        this.repository = repository;
    }

    public void execute(String id){
        repository.delete(id);

    }
}
