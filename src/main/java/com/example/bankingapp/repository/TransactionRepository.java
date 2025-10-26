package com.example.bankingapp.repository;

import com.example.bankingapp.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByFromAccount_IdOrToAccount_IdAndTimestampBetween(Long fromAccountId, Long toAccountId, LocalDateTime start, LocalDateTime end);
    List<Transaction> findByFromAccount_IdOrToAccount_IdAndType(Long fromAccountId, Long toAccountId, String type);
}
