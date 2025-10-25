package com.taskmanager;

import java.util.Scanner;

public class Menu {
    private final TaskManager manager;
    private final Scanner scanner;

    public Menu(TaskManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    public void show() {
        while (true) {
            System.out.println("\n=== Task Manager ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Utils.safeReadInt(scanner);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();
                    manager.addTask(desc);
                }
                case 2 -> manager.viewTasks();
                case 3 -> {
                    System.out.print("Enter task ID: ");
                    int id = Utils.safeReadInt(scanner);
                    manager.markTaskDone(id);
                }
                case 4 -> {
                    System.out.print("Enter task ID: ");
                    int id = Utils.safeReadInt(scanner);
                    manager.deleteTask(id);
                }
                case 5 -> {
                    System.out.println("👋 Exiting Task Manager...");
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}


