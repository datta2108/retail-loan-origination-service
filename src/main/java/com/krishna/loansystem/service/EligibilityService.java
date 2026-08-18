package com.krishna.loansystem.service;
import org.springframework.stereotype.Service;


@Service
public class EligibilityService {
    public double calculateMonthlyPayment(double loanAmount, int loanTermMonths) {
        if (loanTermMonths <= 0) {
            throw new IllegalArgumentException("Loan term must be greater than zero");
        }
        return loanAmount / loanTermMonths;
    }
    
    
    public double calculateDSR(double monthlyIncome, double existingMonthlyCommitments, double 
newLoanMonthlyPayment) {
        if (monthlyIncome <= 0) {
            throw new IllegalArgumentException("Monthly income must be greater than zero");
        }
        return (existingMonthlyCommitments + newLoanMonthlyPayment) / monthlyIncome;
    }
    
    public String calculateRiskLevel(int creditScore, double dsr) {
        if (creditScore >= 700 && dsr <= 0.40) return "LOW";
        if (creditScore >= 600 && dsr <= 0.60) return "MEDIUM";
        return "HIGH";
    }
    
    public String calculateRecommendation(int creditScore, double dsr, double monthlyIncome) {
        if (creditScore >= 650 && dsr <= 0.40 && monthlyIncome >= 3000) return "ELIGIBLE";
        if (creditScore >= 550 && dsr <= 0.60) return "MANUAL_REVIEW";
        return "NOT_ELIGIBLE";
    }
}