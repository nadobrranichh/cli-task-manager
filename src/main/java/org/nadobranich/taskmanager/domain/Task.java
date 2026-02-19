package org.nadobranich.taskmanager.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private Integer id;

    private String title;

    private String description;

    private Date dueDate;

    private Status status;

    private Priority priority;

    @Override
    public String toString(){
        return "Task ID: " + this.id + "\n" +
                "Title: " + this.title + "\n" +
                "Description: " + this.description + "\n" +
                "Due date: " + this.dueDate + "\n" +
                "Status: " + this.status + "\n" +
                "Priority: " + this.priority;
    }
}
