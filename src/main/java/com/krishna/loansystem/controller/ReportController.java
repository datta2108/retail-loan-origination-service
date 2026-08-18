package com.krishna.loansystem.controller;

import com.krishna.loansystem.service.ReportService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")

public class ReportController {
    private final ReportService reportService;
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }
    
    @GetMapping("/loan-summary")
    public List<Map<String, Object>> getCustomerLoanSummary() {
        return reportService.getCustomerLoanSummary();
    }
}