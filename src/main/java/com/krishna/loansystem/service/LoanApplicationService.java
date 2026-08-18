package com.krishna.loansystem.service;
import com.krishna.loansystem.dto.LoanApplicationRequest;
import com.krishna.loansystem.exception.ResourceNotFoundException;
import com.krishna.loansystem.model.Customer;
import com.krishna.loansystem.model.LoanApplication;
import com.krishna.loansystem.model.LoanStatus;
import com.krishna.loansystem.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class LoanApplicationService {
    private final LoanApplicationRepository loanApplicationRepository;
    private final CustomerService customerService;
    private final EligibilityService eligibilityService;
    public LoanApplicationService(LoanApplicationRepository loanApplicationRepository,
    CustomerService customerService,
    EligibilityService eligibilityService) {
    this.loanApplicationRepository = loanApplicationRepository;
    this.customerService = customerService;
    this.eligibilityService = eligibilityService;
    }
    
    
    @Transactional
    public LoanApplication createLoanApplication(LoanApplicationRequest request) {
        Customer customer = customerService.getCustomerById(request.getCustomerId());
        double monthlyPayment = eligibilityService.calculateMonthlyPayment(
                request.getLoanAmount(), request.getLoanTermMonths());
        double dsr = eligibilityService.calculateDSR(
                customer.getMonthlyIncome(), request.getMonthlyCommitments(), monthlyPayment);
        String riskLevel = eligibilityService.calculateRiskLevel(customer.getCreditScore(), dsr);
        String recommendation = eligibilityService.calculateRecommendation(
                customer.getCreditScore(), dsr, customer.getMonthlyIncome());
        LoanApplication loanApplication = new LoanApplication();
        
        
        loanApplication.setCustomer(customer);
        loanApplication.setLoanType(request.getLoanType());
        loanApplication.setLoanAmount(request.getLoanAmount());
        loanApplication.setLoanTermMonths(request.getLoanTermMonths());
        loanApplication.setMonthlyCommitments(request.getMonthlyCommitments());
        loanApplication.setEstimatedMonthlyPayment(monthlyPayment);
        loanApplication.setDebtServiceRatio(dsr);
        loanApplication.setRiskLevel(riskLevel);
        loanApplication.setRecommendation(recommendation);
        loanApplication.setStatus(LoanStatus.PENDING);
        return loanApplicationRepository.save(loanApplication);
    }
       
    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationRepository.findAll();
    }
    
    public LoanApplication getLoanApplicationById(Long id) {
        return loanApplicationRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Loan application " + id + " not found"));
    }
    
    @Transactional
    public LoanApplication updateLoanStatus(Long id, LoanStatus newStatus) {
        LoanApplication loanApplication = getLoanApplicationById(id);
        loanApplication.setStatus(newStatus);
        return loanApplicationRepository.save(loanApplication);
    }
    
    public List<LoanApplication> getHighValueLoans(double amount) {
        return loanApplicationRepository.findHighValueLoans(amount);
    }
}