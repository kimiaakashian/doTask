package com.example.dotask.domain.repository;

import com.example.dotask.domain.model.Task;

import java.util.List;

public interface TaskRepository {
    void save(Task task);
    List<Task> findAll();
    void delete(String id);


}

