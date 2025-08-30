package com.example.demo.accountservice.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionDto {
    private String transactionId;
    private Double amount;
    private String transactionType;
    private LocalDateTime date;
    private String status;
    private String accountId;
    private String toAccountId;
}
