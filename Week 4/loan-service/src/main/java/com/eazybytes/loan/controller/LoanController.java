package com.eazybytes.loan.controller;

import com.eazybytes.loan.entity.Loan;
import com.eazybytes.loan.exception.LoanNotFoundException;
import com.eazybytes.loan.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoanController {

    @Autowired
    private LoanRepository loanRepository;

    @GetMapping("/loans/{customerId}")
    public ResponseEntity<Loan> getLoanDetails(@PathVariable Long customerId) {
        Loan loan = loanRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new LoanNotFoundException(customerId));
        return ResponseEntity.status(HttpStatus.OK).body(loan);
    }

    @PostMapping("/loans")
    public ResponseEntity<Loan> createLoan(@RequestBody Loan loan) {
        Loan savedLoan = loanRepository.save(loan);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLoan);
    }

    @PutMapping("/loans")
    public ResponseEntity<Loan> updateLoan(@RequestBody Loan loan) {
        Loan updatedLoan = loanRepository.save(loan);
        return ResponseEntity.status(HttpStatus.OK).body(updatedLoan);
    }

    @DeleteMapping("/loans/{customerId}")
    public ResponseEntity<String> deleteLoan(@PathVariable Long customerId) {
        Loan loan = loanRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new LoanNotFoundException(customerId));
        loanRepository.deleteById(loan.getLoanNumber());
        return ResponseEntity.status(HttpStatus.OK).body("Loan deleted successfully");
    }

}
