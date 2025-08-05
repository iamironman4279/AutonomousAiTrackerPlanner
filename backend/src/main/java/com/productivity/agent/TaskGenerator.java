package com.productivity.agent;

import com.productivity.model.Task;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskGenerator {
    private RuleEngine ruleEngine;

    public TaskGenerator(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public List<Task> generateDailyTasks(LocalDate date, int existingTaskCount) throws Exception {
        List<Task> tasks = new ArrayList<>();
        // Default tasks
        tasks.add(new Task("Team meeting", LocalDate.now().plusDays(1), "high"));
        tasks.add(new Task("Check emails", LocalDate.now(), "medium"));

        // Apply rules
        String ruleAction = ruleEngine.applyRules(date, existingTaskCount);
        if (ruleAction != null) {
            tasks.add(new Task(ruleAction, date, "low"));
        }
        return tasks;
    }
}
