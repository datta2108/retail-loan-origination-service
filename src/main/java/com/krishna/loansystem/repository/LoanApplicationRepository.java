package com.krishna.loansystem.repository;
import com.krishna.loansystem.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByCustomerId(Long customerId);
    @Query(
            value = """
                    SELECT *
                    FROM LOAN_APPLICATIONS
                    WHERE LOAN_AMOUNT >= :amount
                    ORDER BY LOAN_AMOUNT DESC
                    """,
            nativeQuery = true
    )
    List<LoanApplication> findHighValueLoans(@Param("amount") double amount);
}