package com.example.demo.customerservice.service;

import java.util.Date;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.customerservice.dto.AuthResponse;
import com.example.demo.customerservice.dto.LoginRequest;
import com.example.demo.customerservice.exception.EmailAlreadyExistsException;
import com.example.demo.customerservice.exception.InvalidCredentialsException;
import com.example.demo.customerservice.model.Customer;
import com.example.demo.customerservice.repository.CustomerRepository;
// import com.example.demo.security.JwtUtil;

import io.jsonwebtoken.Jwts;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final String jwtSecret = "ThisIJWtSecretMoveToENVInProduction";

    public AuthResponse register(Customer customer) {
        if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }
        customer.setPassword(encoder.encode(customer.getPassword()));
        Customer savedCustomer = customerRepository.save(customer);

        String token = generateToken(savedCustomer);
        return mapToRespone(savedCustomer, token);
    }

    public AuthResponse login(LoginRequest loginRequest) {
        if (loginRequest.getEmail() == null || loginRequest.getPassword() == null) {
            throw new InvalidCredentialsException("Email and password are required");
        }
        Customer customer = customerRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new InvalidCredentialsException("Invalid Email or Password"));

        if (encoder.matches(loginRequest.getPassword(), customer.getPassword())) {
            String token = generateToken(customer);
            return mapToRespone(customer, token);
        }

        throw new RuntimeException("Invalid Email or Password");
    }

    private String generateToken(Customer customer) {
        byte[] keyBytes = jwtSecret.getBytes();
        SecretKey key = new SecretKeySpec(keyBytes, "HmacSHA256");

        return Jwts.builder()
                .setSubject(customer.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(key)
                .compact();
    }

    private AuthResponse mapToRespone(Customer customer, String token) {
        return new AuthResponse(
            customer.getId(),
            customer.getEmail(),
            token
        );
    }
}
