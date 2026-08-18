package com.krishna.loansystem.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ReportRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReportRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> getCustomerLoanSummary() {

        String sql = """
                SELECT
                    c.ID AS CUSTOMER_ID,
                    c.FULL_NAME AS CUSTOMER_NAME,
                    COUNT(l.ID) AS TOTAL_APPLICATIONS,
                    NVL(SUM(l.LOAN_AMOUNT), 0) AS TOTAL_REQUESTED,
                    NVL(AVG(l.LOAN_AMOUNT), 0) AS AVERAGE_LOAN_AMOUNT,
                    NVL(MAX(l.LOAN_AMOUNT), 0) AS LARGEST_LOAN
                FROM CUSTOMERS c
                LEFT JOIN LOAN_APPLICATIONS l
                    ON c.ID = l.CUSTOMER_ID
                GROUP BY
                    c.ID,
                    c.FULL_NAME
                ORDER BY
                    TOTAL_REQUESTED DESC
                """;

        return jdbcTemplate.queryForList(sql);
    }
}