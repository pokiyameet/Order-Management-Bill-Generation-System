package com.example.Order.controller;

import com.example.Order.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/threshold")
    public String sendThresholdReport() {
        try {
            reportService.sendThresholdReport();
            return "Threshold report sent successfully!";
        } catch (Exception e) {
            return "Error sending threshold report: " + e.getMessage();
        }
    }

    @GetMapping("/daily")
    public String sendDailyReport() {
        try {
            reportService.sendDailyReport();
            return "Daily report sent successfully!";
        } catch (Exception e) {
            return "Error sending daily report: " + e.getMessage();
        }
    }
}
