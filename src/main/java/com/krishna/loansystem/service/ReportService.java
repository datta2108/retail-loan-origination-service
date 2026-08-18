package com.krishna.loansystem.service;

import com.krishna.loansystem.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public List<Map<String, Object>> getCustomerLoanSummary() {
        return reportRepository.getCustomerLoanSummary();
    }
}