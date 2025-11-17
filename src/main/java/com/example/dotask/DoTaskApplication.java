package com.example.dotask;

import com.example.dotask.adapter.TaskController;
import com.example.dotask.infrastructure.InMemoryTaskRepository;
import com.example.dotask.useCase.AddTaskUseCase;
import com.example.dotask.useCase.GetTaskUseCase;
import com.example.dotask.useCase.RemoveTaskUseCase;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DoTaskApplication {

    public static void main(String[] args) {


        var repo = new InMemoryTaskRepository();

        var add = new AddTaskUseCase(repo);
        var get = new GetTaskUseCase(repo);
        var remove = new RemoveTaskUseCase(repo);

        var controller = new TaskController(add, get, remove);

        controller.start();
    }

}
