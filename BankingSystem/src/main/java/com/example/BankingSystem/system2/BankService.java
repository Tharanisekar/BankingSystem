package com.example.BankingSystem.system2;

import com.example.BankingSystem.dto.TransactionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BankService {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public String processTransaction(TransactionRequest request) {

        // Check if card exists
        Card card = cardRepository.findById(request.getCardNumber()).orElse(null);

        if (card == null) {
            return "Invalid Card";
        }

        // Verify PIN
        String enteredPinHash = HashUtil.hashPin(request.getPin());

        if (!enteredPinHash.equals(card.getPinHash())) {
            return "Invalid PIN";
        }

        // Withdraw
        if (request.getType().equalsIgnoreCase("withdraw")) {

            if (card.getBalance() < request.getAmount()) {
                return "Insufficient Balance";
            }

            card.setBalance(card.getBalance() - request.getAmount());

        }

        // Top-up
        else if (request.getType().equalsIgnoreCase("topup")) {

            card.setBalance(card.getBalance() + request.getAmount());

        }

        // Save updated balance
        cardRepository.save(card);

        // Save transaction
        Transaction transaction = new Transaction();
        transaction.setCardNumber(request.getCardNumber());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setStatus("SUCCESS");

        transaction.setTransactionTime(LocalDateTime.now());
        transactionRepository.save(transaction);

        return "Transaction Successful";
    }
    public Double getBalance(String cardNumber){
        Card card=cardRepository.findByCardNumber(cardNumber);
        if(card==null){
            return 0.0;
        }
        return card.getBalance();
    }
}
