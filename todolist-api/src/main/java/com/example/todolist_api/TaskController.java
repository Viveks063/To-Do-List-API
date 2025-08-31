package com.example.todolist_api;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //Creating Task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest taskRequest)
    {
        Task newTask = new Task();
        newTask.setDescription(taskRequest.getDescription());
        newTask.setDueDate(taskRequest.getDueDate());
        Task savedTask = taskRepository.save(newTask);
        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
        
    }

    //Get all the tasks
    @GetMapping
    public ResponseEntity<List<Task>> getAllTask()
    {
        List<Task> tasks = taskRepository.findAll();
        return ResponseEntity.ok(tasks);
    }

    //Get task by Id
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id)
    {

        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isPresent())
        {
            return ResponseEntity.ok(optionalTask.get());
        }
        else
        {
            return ResponseEntity.notFound().build();
        }
    }

    //Update the status of the task
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> updateStatusOfTask(@PathVariable Long id)
    {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }
        Task existingTask = optionalTask.get();
        existingTask.setCompleted(true);

        Task updatedTask = taskRepository.save(existingTask);
        return ResponseEntity.ok(updatedTask);
    }

    //Update the entire task details
    @PostMapping("/{id}")
    public ResponseEntity<Task> updateTaskDetails(@PathVariable Long id, @RequestBody TaskRequest taskRequest)
    {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if(optionalTask.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }

        Task existingTask = optionalTask.get();
        existingTask.setDescription(taskRequest.getDescription());
        existingTask.setDueDate(taskRequest.getDueDate());
        Task updatedTask = taskRepository.save(existingTask);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id)
    {
        if(!taskRepository.existsById(id))
        {
            return ResponseEntity.notFound().build();
        }

        taskRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
