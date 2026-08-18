package com.krishna.loansystem.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
@Entity
@Table(name = "CUSTOMERS")
public class Customer {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "customer_sequence_generator"
    )
    @SequenceGenerator(
            name = "customer_sequence_generator",
            sequenceName = "CUSTOMER_SEQ",
            allocationSize = 1
    )
    private Long id;
    @NotBlank(message = "Full name is required")
    @Column(name = "FULL_NAME", nullable = false)
    private String fullName;
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Column(name = "EMAIL", nullable = false, unique = true)
    private String email;
    @NotBlank(message = "Phone number is required")
    @Column(name = "PHONE_NUMBER", nullable = false)
    private String phoneNumber;
    @Positive(message = "Monthly income must be greater than zero")
    @Column(name = "MONTHLY_INCOME", nullable = false)
    private double monthlyIncome;
    @Min(value = 300, message = "Credit score cannot be below 300")
    @Max(value = 850, message = "Credit score cannot exceed 850")
    @Column(name = "CREDIT_SCORE", nullable = false)
    private int creditScore;
    public Customer() {}
    public Customer(String fullName, String email, String phoneNumber,
                    double monthlyIncome, int creditScore) {
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(double monthlyIncome) { this.monthlyIncome = monthlyIncome; }
    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }
}