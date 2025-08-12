package org.igor.service;

import org.igor.exception.TaskNotFoundException;
import org.igor.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ManagerTaskServiceTest {
  private ManagerTaskService service;

  @BeforeEach
  void setUp() {
    service = new ManagerTaskService();
  }

  @Test
  void shouldAddTaskSuccessfully() {
    Task task = service.addTask("Estudar", LocalDate.now().plusDays(1));
    assertNotNull(task);
    assertEquals("Estudar", task.title());
  }

  @Test
  void shouldFindTaskById() {
    Task task = service.addTask("Estudar", LocalDate.now().plusDays(1));
    Task found = service.findById(task.id());
    assertEquals(task.id(), found.id());
  }

  @Test
  void shouldThrowWhenTaskNotFound() {
    assertThrows(TaskNotFoundException.class, () -> service.findById(99L));
  }

  @Test
  void shouldMarkTaskAsCompleted() {
    Task task = service.addTask("Estudar", LocalDate.now().plusDays(1));
    Task completed = service.markAsCompleted(task.id());
    assertTrue(completed.completed());
  }
}
