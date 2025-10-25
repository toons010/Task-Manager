package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int idCounter = 1;

    public void addTask(String description) {
        tasks.add(new Task(idCounter++, description));
        System.out.println("✅ Task added successfully.");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    public void markTaskDone(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markCompleted();
                System.out.println("✅ Task marked as completed!");
                return;
            }
        }
        System.out.println("⚠️ Task not found.");
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
        System.out.println("🗑️ Task deleted if it existed.");
    }
}
