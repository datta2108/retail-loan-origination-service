package com.krishna.loansystem.controller;
import com.krishna.loansystem.dto.LoanApplicationRequest;
import com.krishna.loansystem.model.LoanApplication;
import com.krishna.loansystem.model.LoanStatus;
import com.krishna.loansystem.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {
    private final LoanApplicationService loanApplicationService;
    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanApplication createLoanApplication(@Valid @RequestBody LoanApplicationRequest request) {
        return loanApplicationService.createLoanApplication(request);
    }
    @GetMapping
    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationService.getAllLoanApplications();
    }
    @GetMapping("/{id}")
    public LoanApplication getLoanApplication(@PathVariable Long id) {
        return loanApplicationService.getLoanApplicationById(id);
    }
    @PutMapping("/{id}/status")
    public LoanApplication updateLoanStatus(@PathVariable Long id, @RequestParam LoanStatus status) {
        return loanApplicationService.updateLoanStatus(id, status);
    }
    @GetMapping("/high-value")
    public List<LoanApplication> getHighValueLoans(@RequestParam double amount) {
        return loanApplicationService.getHighValueLoans(amount);
    }
}