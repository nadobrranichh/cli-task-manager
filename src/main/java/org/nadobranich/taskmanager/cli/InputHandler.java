package org.nadobranich.taskmanager.cli;

import org.nadobranich.taskmanager.domain.Priority;
import org.nadobranich.taskmanager.domain.Status;
import org.nadobranich.taskmanager.domain.Task;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class InputHandler {
    public static Task createTaskFromInput(Scanner scanner) {

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Due date (yyyy-MM-dd): ");
        Date dueDate;
        while (true) {
            try {
                String input = scanner.nextLine();
                dueDate = new SimpleDateFormat("yyyy-MM-dd").parse(input);
                break;
            } catch (ParseException e) {
                System.out.print("Invalid date format. Try again (yyyy-MM-dd): ");
            }
        }

        Status status;
        while (true) {
            System.out.print("Status (TODO, IN_PROGRESS, DONE): ");
            try {
                status = Status.valueOf(scanner.nextLine().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status.");
            }
        }

        Priority priority;
        while (true) {
            System.out.print("Priority (LOW, MEDIUM, HIGH): ");
            try {
                priority = Priority.valueOf(scanner.nextLine().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority.");
            }
        }

        //taking last 5 digits of system time as task id
        String newIdString = System.currentTimeMillis()+"";
        int newId = Integer.parseInt(newIdString.substring(newIdString.length() - 5));

        return Task.builder()
                .id(newId)
                .title(title)
                .description(description)
                .dueDate(dueDate)
                .status(status)
                .priority(priority)
                .build();
    }

}
