package com.krishna.loansystem.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "LOAN_APPLICATIONS")


public class LoanApplication {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,generator = "loan_sequence_generator" )
    
    @SequenceGenerator(name = "loan_sequence_generator",sequenceName = "LOAN_APPLICATION_SEQ", allocationSize = 1)
    private Long id;
    
    @ManyToOne
    @JoinColumn( name = "CUSTOMER_ID", nullable = false)
    private Customer customer;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "LOAN_TYPE", nullable = false)
    private LoanType loanType;
    
    @Column(name = "LOAN_AMOUNT", nullable = false)
    private double loanAmount;
    
    @Column(name = "LOAN_TERM_MONTHS", nullable = false)
    private int loanTermMonths; 
    
    @Column(name = "MONTHLY_COMMITMENTS", nullable = false)
    private double monthlyCommitments;
    
    @Column(name = "ESTIMATED_MONTHLY_PAYMENT", nullable = false)
    private double estimatedMonthlyPayment;
    
    @Column(name = "DEBT_SERVICE_RATIO", nullable = false)
    private double debtServiceRatio;
    
    @Column(name = "RISK_LEVEL", nullable = false)
    private String riskLevel;
    
    @Column(name = "RECOMMENDATION", nullable = false)
    private String recommendation;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private LoanStatus status;
    
    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;
    
    public LoanApplication(){}
        
        @PrePersist
        public void beforeInsert(){
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (status == null) status = LoanStatus.PENDING;
    }
        
     public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LoanType getLoanType() { return loanType; }
    public void setLoanType(LoanType loanType) { this.loanType = loanType; }
    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }
    public int getLoanTermMonths() { return loanTermMonths; }
    public void setLoanTermMonths(int loanTermMonths) { this.loanTermMonths = loanTermMonths; }
    public double getMonthlyCommitments() { return monthlyCommitments; }
    public void setMonthlyCommitments(double monthlyCommitments) { this.monthlyCommitments = 
monthlyCommitments; }
    public double getEstimatedMonthlyPayment() { return estimatedMonthlyPayment; }
    public void setEstimatedMonthlyPayment(double estimatedMonthlyPayment) { this.estimatedMonthlyPayment = 
estimatedMonthlyPayment; }
    public double getDebtServiceRatio() { return debtServiceRatio; }
    public void setDebtServiceRatio(double debtServiceRatio) { this.debtServiceRatio = debtServiceRatio; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
    public LoanStatus getStatus() { return status; }
    public void setStatus(LoanStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
    


    
 
    
  
    
