package com.example.dotask.adapter;

import com.example.dotask.useCase.AddTaskUseCase;
import com.example.dotask.useCase.GetTaskUseCase;
import com.example.dotask.useCase.RemoveTaskUseCase;
import lombok.AllArgsConstructor;

import java.util.Scanner;

@AllArgsConstructor
public class TaskController {
    private final AddTaskUseCase addTask;
    private final GetTaskUseCase getTask;
    private final RemoveTaskUseCase removeTask;

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.printf("\n1) Add Task  2) List Tasks  3) Remove Task  0) Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    addTask.execute(id, title);
                }
                case 2 -> getTask.execute().forEach(
                        t -> System.out.println(t.getId() + " - " + t.getDescription())
                );
                case 3 -> {
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();
                    removeTask.execute(id);
                }
                case 0 -> {
                    return;
                }
            }
        }
    }
}


