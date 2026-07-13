package com.eazybytes.account.controller;

import com.eazybytes.account.entity.Account;
import com.eazybytes.account.exception.AccountNotFoundException;
import com.eazybytes.account.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AccountController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/accounts/{customerId}")
    public ResponseEntity<Account> getAccountDetails(@PathVariable Long customerId) {
        Account account = accountRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new AccountNotFoundException(customerId));
        return ResponseEntity.status(HttpStatus.OK).body(account);
    }

    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account savedAccount = accountRepository.save(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAccount);
    }

    @PutMapping("/accounts")
    public ResponseEntity<Account> updateAccount(@RequestBody Account account) {
        Account updatedAccount = accountRepository.save(account);
        return ResponseEntity.status(HttpStatus.OK).body(updatedAccount);
    }

    @DeleteMapping("/accounts/{customerId}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long customerId) {
        Account account = accountRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new AccountNotFoundException(customerId));
        accountRepository.deleteById(account.getAccountNumber());
        return ResponseEntity.status(HttpStatus.OK).body("Account deleted successfully");
    }

}