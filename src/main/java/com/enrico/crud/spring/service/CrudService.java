package com.enrico.crud.spring.service;

import com.enrico.crud.spring.entity.Task;
import com.enrico.crud.spring.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CrudService {


    private final List<Task> taskList = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong();


    public void addTask(Task task){
        task.setId(idGenerator.incrementAndGet());
        taskList.add(task);
    }


    public List<Task> getAllTasks(){
        return taskList;
    }


    public Task getTaskById(Long id) {
        if (id == null){
            throw new IllegalArgumentException("Id cant be NULL.");
        }
        return taskList.stream()
                .filter(task -> Objects.equals(task.getId(), id))
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public void updateTask(Long id, Task task){
        if (id == null){
            throw new IllegalArgumentException("Id cant be NULL.");
        }
        Task oldTask = taskList.stream()
                .filter(t -> Objects.equals(t.getId(), id))
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(id));

        oldTask.setTitle(task.getTitle());
        oldTask.setDescription(task.getDescription());
    }

    public void deleteTask(Long id){
        if (id == null){
            throw new IllegalArgumentException("Id cant be NULL.");
        }
        boolean removed = taskList.removeIf(task -> Objects.equals(task.getId(), id));
        if (!removed){
            throw new TaskNotFoundException(id);
        }
    }
}

