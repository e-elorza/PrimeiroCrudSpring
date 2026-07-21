package com.enrico.crud.spring.controller;

import com.enrico.crud.spring.entity.Task;
import com.enrico.crud.spring.services.CrudService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        try {
            return crudService.getTaskById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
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
