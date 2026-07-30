package com.example.BankingSystem.system1;

import com.example.BankingSystem.dto.TransactionRequest;
import com.example.BankingSystem.system2.BankService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    @Autowired
    private BankService bankService;

    @PostMapping
    public String processTransaction(@Valid @RequestBody  TransactionRequest request) {

        // Check if card number is present
        if (request.getCardNumber() == null || request.getCardNumber().isEmpty()) {
            return "Card Number is Required";
        }

        // Check if PIN is present
        if (request.getPin() == null || request.getPin().isEmpty()) {
            return "PIN is Required";
        }

        // Check amount
        if (request.getAmount() <= 0) {
            return "Invalid Amount";
        }

        // Check transaction type
        if (!request.getType().equalsIgnoreCase("withdraw")
                && !request.getType().equalsIgnoreCase("topup")) {
            return "Invalid Transaction Type";
        }

        // Routing Logic
        if (!request.getCardNumber().startsWith("4")) {
            return "Card Range Not Supported";
        }

        // Call System 2
        return bankService.processTransaction(request);
    }
}

