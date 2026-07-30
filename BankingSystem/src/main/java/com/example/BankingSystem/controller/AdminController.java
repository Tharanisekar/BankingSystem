package com.example.BankingSystem.controller;

import com.example.BankingSystem.system2.Transaction;
import com.example.BankingSystem.system2.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private TransactionRepository transactionRepository;

    @GetMapping("api/admin/transactions")
    public List<Transaction> getAllTransactions(){
        return
                transactionRepository.findAll();
    }
}
