package com.productivity.api;

import com.productivity.model.Task;
import com.productivity.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired private TaskService taskService;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping("/parse")
    public Task parseAndCreateTask(@RequestBody String naturalLanguageInput) {
        // In real setup, call Python NLP via REST; mocked here
        Task parsedTask = new Task(naturalLanguageInput, null, "medium");  // Replace with actual call
        return taskService.saveTask(parsedTask);
    }
}
