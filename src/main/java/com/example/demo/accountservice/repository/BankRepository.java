package com.example.demo.accountservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.accountservice.model.Bank;

public interface BankRepository extends MongoRepository<Bank, String> {

}
