package com.productivity.service;

import com.productivity.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuggestionService {
    @Autowired private TaskService taskService;

    public String getSuggestion() {
        List<Task> tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            return "You're idle! How about adding a new goal?";
        } else if (tasks.size() > 10) {
            return "Overloaded! Prioritize high-priority tasks first.";
        }
        return "Keep going!";
    }
}
