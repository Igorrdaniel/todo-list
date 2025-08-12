package org.igor.service;

import org.igor.exception.TaskNotFoundException;
import org.igor.model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ManagerTaskService {

  private final List<Task> tasks = new ArrayList<>();
  private Long currentId = 1L;

  public Task addTask(String title, LocalDate date) {
    Task task = new Task(currentId++, title, false, date);
    tasks.add(task);

    return task;
  }

  public List<Task> getAllTasks() {
    return new ArrayList<>(tasks);
  }

  public Task findById(Long id) {
    return tasks.stream()
        .filter(t -> t.id().equals(id))
        .findFirst()
        .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
  }

  public Task markAsCompleted(Long id) {
    Task task = findById(id);
    Task updated = new Task(task.id(), task.title(), true, task.date());
    tasks.remove(task);
    tasks.add(updated);
    return updated;
  }

  public List<Task> findOverdueTasks() {
    LocalDate today = LocalDate.now();
    return tasks.stream()
        .filter(t -> !t.completed() && t.date().isBefore(today))
        .collect(Collectors.toList());
  }
}
