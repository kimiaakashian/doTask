package com.example.dotask.infrastructure;

import com.example.dotask.domain.model.Task;
import com.example.dotask.domain.repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTaskRepository implements TaskRepository {
    private final List<Task> tasks =new ArrayList<>();

    @Override
    public void save(Task task) {
        tasks.add(task);
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    @Override
    public void delete(String id) {
        tasks.removeIf(t->t.getId().equals(id));

    }
}
