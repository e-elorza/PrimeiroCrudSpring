package com.enrico.crud.spring.controller;

import com.enrico.crud.spring.entity.Task;
import com.enrico.crud.spring.services.CrudService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CrudController {


    private final CrudService crudService;

    public CrudController(CrudService crudService){
        this.crudService = crudService;
    }

    @PostMapping("/tasks")
    public void postTask(@RequestBody Task task){
        crudService.addTask(task);
    }

    @GetMapping("/tasks")
    public List<Task> getTaskList(){
        return crudService.getAllTasks();
    }

    @GetMapping("/tasks/{id}")
    public Optional<Task> getTaskById(@PathVariable Long id) throws Exception {
        return crudService.getTaskById(id);
    }

    @PutMapping("/tasks/{id}")
    public void updateTask(@PathVariable Long id, @RequestBody Task task){
        crudService.updateTask(id, task);
    }

    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable Long id){
        crudService.deleteTask(id);
    }
}
