package org.nadobranich.taskmanager;

import org.nadobranich.taskmanager.cli.InputHandler;
import org.nadobranich.taskmanager.domain.Priority;
import org.nadobranich.taskmanager.domain.Status;
import org.nadobranich.taskmanager.domain.Task;
import org.nadobranich.taskmanager.services.TasksService;
import org.nadobranich.taskmanager.util.TasksPrinter;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    static void main() {

        TasksService service = new TasksService();

        while (true) {
            System.out.println("\nTASK MANAGER");
            System.out.println("What would you like to do?");
            System.out.println("1. Create a new task");
            System.out.println("2. Change task's priority");
            System.out.println("3. Change task's status");
            System.out.println("4. Delete a task");
            System.out.println("5. List tasks by priorities");
            System.out.println("6. List tasks by statuses");
            System.out.println("7. Output task's data");
            System.out.println("0. Exit");

            Scanner scanner = new Scanner(System.in);
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 0 || choice > 7) {
                System.out.println("Please choose an option between 0 and 7");
                continue;
            }
            switch (choice) {
                case 0 -> System.exit(0);
                case 1 -> {
                    Task newTask = InputHandler.createTaskFromInput(new Scanner(System.in));
                    service.addTask(newTask);
                    System.out.println("Task created! Id:" + newTask.getId());
                }
                case 2 -> {
                    System.out.print("Enter task ID: ");

                    int taskId = Integer.parseInt(scanner.nextLine()); // safer than nextInt()

                    Priority newPriority;
                    while (true) {
                        System.out.print("Enter new priority (LOW, MEDIUM, HIGH): ");
                        try {
                            newPriority = Priority.valueOf(scanner.nextLine().toUpperCase());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid priority. Try again.");
                        }
                    }

                    if(service.changeTaskPriority(taskId, newPriority))
                        System.out.println("Priority updated successfully!");
                    else System.out.println("Task with this ID wasn't found");
                }
                case 3 -> {
                    System.out.print("Enter task ID: ");

                    int taskId = Integer.parseInt(scanner.nextLine());

                    Status newStatus;
                    while (true) {
                        System.out.print("Enter new status (TODO, IN_PROGRESS, DONE): ");
                        try {
                            newStatus = Status.valueOf(scanner.nextLine().toUpperCase());
                            break;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid status. Try again.");
                        }
                    }

                    if(service.changeTaskStatus(taskId, newStatus))
                        System.out.println("Status updated successfully!");
                    else System.out.println("Task with this ID wasn't found");
                }
                case 4 -> {
                    System.out.print("Enter task ID: ");
                    int taskId = Integer.parseInt(scanner.nextLine());

                    if(service.deleteTask(taskId))
                        System.out.println("Task deleted successfully!");
                    else System.out.println("Task with this ID wasn't found");
                }
                case 5 -> {
                    TasksPrinter.printByKeys(service.groupByPriorities());
                }
                case 6 -> {
                    TasksPrinter.printByKeys(service.groupByStatuses());
                }
                case 7 -> {
                    System.out.print("Enter task ID: ");
                    int taskId = Integer.parseInt(scanner.nextLine());
                    Optional<Task> task = service.findById(taskId);
                    task.ifPresent(System.out::println);
                }
            }
        }
    }
}

/*
add a new task
delete a task
change status
change priority
list all the tasks by status / by priority
 */


//        8. Task/To-Do Manager
//        Description: Manage tasks with priorities, due dates, and statuses.
//                Collections & Streams Use:
//        List<Task> for tasks
//        Streams to filter by status (completed/pending), sort by due date, group by priority.
