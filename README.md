# Retail Loan Origination Service

A full-stack retail loan origination learning project built with **Java 21, Spring Boot, Oracle Database, JPA/Hibernate, JdbcTemplate, HTML, CSS and JavaScript**.

The system demonstrates a simplified retail lending workflow where staff can create customers, submit loan applications, calculate a basic DSR-based eligibility result, update application status and view portfolio reports.

A separate customer-facing demo portal is also included for viewing profile and application information.

> This is an independent learning project.  
> The loan calculations, risk levels and eligibility rules are simplified for demonstration purposes and do not represent any real bank's lending policies.

---

## Features

### Staff Dashboard

- Create customers
- View customer records
- Create loan applications
- Calculate estimated monthly repayment
- Calculate Debt Service Ratio (DSR)
- Assign simplified risk levels
- Generate eligibility recommendations
- View all loan applications
- Update loan application status
- View high-value loans
- View Oracle SQL portfolio reports

### Customer Demo Portal

- Demo customer login using Customer ID and name
- View customer profile
- View customer loan applications
- View loan amount
- View estimated monthly payment
- View DSR
- View risk level
- View recommendation
- View application status

The customer portal uses a simple demo login only and does not implement real authentication.

---

## Technology Stack

### Backend

- Java 21
- Spring Boot 4.0.7
- Maven
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Validation
- JdbcTemplate
- Oracle JDBC Driver
- SpringDoc OpenAPI / Swagger

### Database

- Oracle Database
- Oracle sequences
- Foreign keys
- Native Oracle SQL
- Aggregate reporting queries

### Frontend

- HTML5
- CSS3
- JavaScript
- Fetch API

---

## Architecture

```text
Staff Dashboard / Customer Portal
                |
                | HTTP / JSON
                v
        Spring Boot REST API
                |
        Controller Layer
                |
        Service Layer
                |
        Repository Layer
          /           \
         /             \
       JPA          Native SQL
       |             JdbcTemplate
         \             /
          \           /
           Oracle Database
