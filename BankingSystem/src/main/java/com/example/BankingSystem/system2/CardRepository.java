package com.example.BankingSystem.system2;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card,String> {
  Card findByCardNumber(String cardNumber);
}
