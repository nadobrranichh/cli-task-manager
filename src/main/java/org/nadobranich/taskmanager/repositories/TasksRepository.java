package org.nadobranich.taskmanager.repositories;

import org.nadobranich.taskmanager.domain.Priority;
import org.nadobranich.taskmanager.domain.Status;
import org.nadobranich.taskmanager.domain.Task;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class TasksRepository {

    private List<Task> tasks  = new ArrayList<>();


    public void addTask(Task newTask){
        tasks.add(newTask);
    }

    public List<Task> getAll(){
        return tasks;
    }

    public Optional<Task> findById(int id){
        return tasks.stream().filter(task-> task.getId() == id).findFirst();
    }

    public boolean removeById(int id){
        Optional<Task> foundTask = tasks.stream().filter(task-> task.getId() == id).findFirst();
        if(foundTask.isPresent()){
            tasks.remove(foundTask.get());
            //task got deleted
            return true;
        }
        //task didn't exist
        return false;
    }

    public boolean changeTaskStatus(long id, Status newStatus) {
        for(Task task: tasks){
            if (task.getId() == id) {
                task.setStatus(newStatus);
                // task's status got changed
                return true;
            }
        }
        // the task wasn't found
        return false;
    }

    public boolean changeTaskPriority(long id, Priority newPriority){
        for(Task task: tasks){
            if (task.getId() == id) {
                task.setPriority(newPriority);
                // task's priority got changed
                return true;
            }
        }
        // the task wasn't found
        return false;
    }

}
