package com.krishna.loansystem.dto;
import com.krishna.loansystem.model.LoanType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
public class LoanApplicationRequest {
    @NotNull(message = "Customer ID is required")
    private Long customerId;
    @NotNull(message = "Loan type is required")
    private LoanType loanType;
    @Positive(message = "Loan amount must be greater than zero")
    private double loanAmount;
    @Min(value = 1, message = "Loan term must be at least one month")
    private int loanTermMonths;
    @PositiveOrZero(message = "Monthly commitments cannot be negative")
    private double monthlyCommitments;
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public LoanType getLoanType() { return loanType; }
    public void setLoanType(LoanType loanType) { this.loanType = loanType; }
    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }
    public int getLoanTermMonths() { return loanTermMonths; }
    public void setLoanTermMonths(int loanTermMonths) { this.loanTermMonths = loanTermMonths; }
    public double getMonthlyCommitments() { return monthlyCommitments; }
    public void setMonthlyCommitments(double monthlyCommitments) { this.monthlyCommitments = 
monthlyCommitments; }
}