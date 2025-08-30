package com.example.demo.accountservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.accountservice.model.Account;
import com.example.demo.accountservice.model.Transaction;
import com.example.demo.accountservice.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping
    public ResponseEntity<List<Account>> getAccounts(@RequestParam String customerId) {
        return new ResponseEntity<>(accountService.getAccountsByCustomerId(customerId), HttpStatus.OK);
    }

    @GetMapping("/{id}/statements") 
    public ResponseEntity<List<Transaction>> getStatements(@PathVariable String id) {
        return new ResponseEntity<>(accountService.getAccountStatements(id), HttpStatus.OK);
    }

    @GetMapping("/total-balance")
    public ResponseEntity<Double> getTotalBalance(@RequestParam String customerId) {
        return new ResponseEntity<>(accountService.getTotalBalance(customerId), HttpStatus.OK);
    }
}
