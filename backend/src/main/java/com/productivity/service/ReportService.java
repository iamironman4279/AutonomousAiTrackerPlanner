package com.productivity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {
    @Autowired private TaskService taskService;
    private String lastReport;

    public void generateWeeklyReport() {
        LocalDate weekAgo = LocalDate.now().minusDays(7);
        List<Task> tasks = taskService.getAllTasks();  // Simplified; filter by date in real
        int total = tasks.size();
        long completed = tasks.stream().filter(Task::isDone).count();
        double percentage = (total > 0) ? (completed * 100.0 / total) : 0;
        lastReport = "Great job! You completed " + percentage + "% of your tasks this week!";
    }

    public String getLastReport() {
        return lastReport;
    }
}
