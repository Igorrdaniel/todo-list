package org.igor;

import org.igor.service.ManagerTaskService;

import java.time.LocalDate;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {

    ManagerTaskService service = new ManagerTaskService();

    service.addTask("Estudar Java 21", LocalDate.now().plusDays(2));
    service.addTask("Finalizar projeto", LocalDate.now().minusDays(1));

    System.out.println("Todas as tarefas:");
    service.getAllTasks().forEach(System.out::println);

    System.out.println("\nAtrasadas:");
    service.findOverdueTasks().forEach(System.out::println);
  }
}
