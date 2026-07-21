package com.enrico.crud.spring.services;

import com.enrico.crud.spring.entity.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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


    public Optional<Task> getTaskById(Long id) throws Exception {
        if (id == null){
            throw new Exception("Id cant be NULL.");
        }
        return taskList.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
    }

    public void updateTask(Long id, Task task){
        for (Task oldTask : taskList){
            if (oldTask.getId() == id){
                oldTask.setTitle(task.getTitle());
                oldTask.setDescription(task.getDescription());
            }
        }
    }

    public void deleteTask(Long id){
        taskList.removeIf(task -> task.getId() == id);
    }
}
