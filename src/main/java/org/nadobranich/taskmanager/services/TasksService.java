package org.nadobranich.taskmanager.services;

import org.nadobranich.taskmanager.domain.Priority;
import org.nadobranich.taskmanager.domain.Status;
import org.nadobranich.taskmanager.domain.Task;
import org.nadobranich.taskmanager.repositories.TasksRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TasksService {

    private TasksRepository tasksRepository = new TasksRepository();

    public Map<Status, List<Task>> groupByStatuses(){
        return tasksRepository.getAll()
                .stream()
                .collect(Collectors.groupingBy(Task::getStatus));
    }

    public Map<Priority, List<Task>> groupByPriorities(){
        return tasksRepository.getAll()
                .stream()
                .collect(Collectors.groupingBy(Task::getPriority));
    }

    public void addTask(Task newTask){
        tasksRepository.addTask(newTask);
    }

    public boolean deleteTask(int id){
        return tasksRepository.removeById(id);
    }

    public Optional<Task> findById(int id){
        return tasksRepository.findById(id);
    }

    public boolean changeTaskStatus(long id, Status newStatus){
        return tasksRepository.changeTaskStatus(id, newStatus);
    }

    public boolean changeTaskPriority(long id, Priority newPriority){
        return tasksRepository.changeTaskPriority(id, newPriority);
    }
}
