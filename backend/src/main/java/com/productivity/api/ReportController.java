package com.productivity.api;

import com.productivity.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {
    @Autowired private ReportService reportService;

    @GetMapping("/weekly")
    public String getWeeklyReport() {
        return reportService.getLastReport();
    }
}
