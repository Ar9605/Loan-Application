package com.test3.loan_application.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
public class LoanApplication {
    private Long id;
    private String applicationNumber;
    private String applicantName;
    private String status;
    private Double loanAmount;
    private String panCardNumber;
}