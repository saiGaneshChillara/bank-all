package com.example.demo.accountservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.accountservice.exception.ResourceNotFoundException;
import com.example.demo.accountservice.model.Account;
import com.example.demo.accountservice.model.Transaction;
import com.example.demo.accountservice.repository.AccountRepository;
import com.example.demo.accountservice.repository.TransactionRepository;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Account> getAccountsByCustomerId(String customerId) {
        List<Account> accounts = accountRepository.findByCustomerId(customerId);

        if (accounts.isEmpty()) {
            throw new ResourceNotFoundException("No accounts for this customer" + customerId);
        }

        return accounts;
    }

    public List<Transaction> getAccountStatements(String accountId) {
        if (!accountRepository.existsById(accountId)) {
            throw new ResourceNotFoundException("Account not found: " + accountId);
        }

        List<Transaction> transactions = transactionRepository.findByAccountId(accountId);
        if (transactions.isEmpty()) {
            throw new ResourceNotFoundException("No transactions found");
        }

        return transactions;
    }

    public Double getTotalBalance(String customerId) {
        List<Account> accounts = getAccountsByCustomerId(customerId);
        return accounts.stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
}
