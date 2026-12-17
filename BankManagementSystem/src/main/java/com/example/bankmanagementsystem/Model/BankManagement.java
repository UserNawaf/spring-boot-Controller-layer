package com.example.bankmanagementsystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.RestController;

@Data
@AllArgsConstructor
public class BankManagement {

        private String id;
        private String username;
        private double balance;
    }

