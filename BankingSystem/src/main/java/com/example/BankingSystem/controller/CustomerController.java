package com.example.BankingSystem.controller;

import com.example.BankingSystem.dto.TransactionRequest;
import com.example.BankingSystem.system2.Card;
import com.example.BankingSystem.system2.Transaction;
import com.example.BankingSystem.system2.CardRepository;
import com.example.BankingSystem.system2.TransactionRepository;
import com.example.BankingSystem.system2.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.BankingSystem.entity.User;
import com.example.BankingSystem.repository.UserRepository;
import org.springframework.ui.Model; import org.springframework.stereotype.Controller;
import java.util.List;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.example.BankingSystem.service.CustomUserDetailsService;
@Controller
@RequestMapping("/admin")
public class CustomerController {
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BankService bankService;
   @Autowired
   private UserRepository userRepository;
    // View Balance
    @GetMapping("/balance/{cardNumber}")


    public double getBalance(@PathVariable String cardNumber) {

        Card card = cardRepository.findById(cardNumber).orElse(null);

        if (card == null) {
            return 0;
        }

        return card.getBalance();
    }
@GetMapping("/customers")
public String customers(Model model){
        model.addAttribute("customers",customUserDetailsService.getAllCustomers());
        return "customers";
}
    @GetMapping("/customers/new")
    public String showNewCustomerForm(Model model){
        model.addAttribute("customer",new User());
        return "new-customer";
    }
    @PostMapping("/customers/save")
    public String saveCustomer(@ModelAttribute User user){
        userRepository.save(user);
        return "redirect:/admin/customers";
    }

    // View Transaction History
    @GetMapping("/transactions/{cardNumber}")
    public List<Transaction> getTransactions(@PathVariable String cardNumber) {

        return transactionRepository.findByCardNumber(cardNumber);
    }

    // Top-up
    @PostMapping("/topup")
    public String topup(@RequestBody TransactionRequest request) {

        request.setType("topup");

        return bankService.processTransaction(request);
    }
}

