package com.productivity.agent;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class RuleEngine {
    private JsonNode rules;

    public RuleEngine() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        this.rules = mapper.readTree(new File("src/main/resources/rules/default-rules.json"));
    }

    public String applyRules(LocalDate date, int taskCount) {
        DayOfWeek day = date.getDayOfWeek();
        for (JsonNode rule : rules.get("rules")) {
            String condition = rule.get("condition").asText();
            if (condition.contains("Sunday") && day == DayOfWeek.SUNDAY && taskCount == 0) {
                return rule.get("action").asText();
            }
        }
        return null;
    }
}
