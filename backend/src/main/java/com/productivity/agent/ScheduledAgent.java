package com.productivity.agent;

import com.productivity.service.ReportService;
import com.productivity.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class ScheduledAgent {
    @Autowired private TaskService taskService;
    @Autowired private ReportService reportService;
    @Autowired private TaskGenerator taskGenerator;
    @Autowired private RuleEngine ruleEngine;

    @Scheduled(cron = "0 0 7 * * ?")  // Daily at 7AM
    public void runDaily() throws Exception {
        LocalDate today = LocalDate.now();
        // Generate and add tasks
        int existingCount = taskService.getTaskCount();
        taskGenerator.generateDailyTasks(today, existingCount).forEach(taskService::saveTask);

        // Cleanup done tasks older than 3 days
        taskService.cleanupOldDoneTasks();

        // Generate report
        reportService.generateWeeklyReport();
    }
}
