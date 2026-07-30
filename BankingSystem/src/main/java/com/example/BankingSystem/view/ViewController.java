package com.example.BankingSystem.view;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import com.example.BankingSystem.system2.TransactionRepository;
import com.example.BankingSystem.dto.TransactionRequest;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.example.BankingSystem.system2.BankService;




@Controller
public class ViewController {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BankService bankService;

    @GetMapping("/")
   public String home(){
       return "home";
   }

   @GetMapping("/customer")
   public String customer(){
        return "customer";
   }

   @GetMapping("/admin")
    public String admin(){
        return "admin";
   }
   @GetMapping("/customer/balance")
    public String balance(Model model){
        String cardNumber="4123456789012345";
        Double balance=bankService.getBalance(cardNumber);
        model.addAttribute("balance",balance);
        return "balance";
   }
   @GetMapping("/customer/transactions")
    public String transactions(Model model){
        model.addAttribute("transactions",transactionRepository.findAll());
        return "transactions";
   }
  @GetMapping("/customer/topup")
    public String topupPage(){
        return "topup";
  }
//  @PostMapping("/customer/topup")
//    public String topup(@ModelAttribute TransactionRequest request){
//        request.setType("topup");
//        bankService.processTransaction(request);
//        return "redirect:/customer";
//  }
    @GetMapping("/admin/transactions")
    public String adminTransactions(Model model){
        model.addAttribute("transcations",transactionRepository.findAll());
        return "admin-transactions";
    }
}

