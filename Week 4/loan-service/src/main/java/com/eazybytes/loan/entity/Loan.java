package com.eazybytes.loan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

    @Id
    private Long loanNumber;

    private Long customerId;

    private String loanType;

    private Long totalLoan;

    private Long amountPaid;

    private Long outstandingAmount;

}
