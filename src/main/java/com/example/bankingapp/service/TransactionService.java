package com.example.bankingapp.service;

import com.example.bankingapp.model.Account;
import com.example.bankingapp.model.Transaction;
import com.example.bankingapp.repository.AccountRepository;
import com.example.bankingapp.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction deposit(Long accountId, Double amount) {
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setType("DEPOSIT");
        transaction.setToAccount(account);
        return transactionRepository.save(transaction);
    }

    public Transaction withdraw(Long accountId, Double amount) {
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new RuntimeException("Account not found"));
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setType("WITHDRAWAL");
        transaction.setFromAccount(account);
        return transactionRepository.save(transaction);
    }

    public Transaction transfer(Long fromAccountId, Long toAccountId, Double amount) {
        withdraw(fromAccountId, amount);
        deposit(toAccountId, amount);

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setType("TRANSFER");
        transaction.setFromAccount(accountRepository.findById(fromAccountId).get());
        transaction.setToAccount(accountRepository.findById(toAccountId).get());
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionHistory(Long accountId, String type, LocalDateTime start, LocalDateTime end) {
        if (type != null && start != null && end != null) {
            return transactionRepository.findByAccountIdAndTypeAndTimestampBetween(accountId, type, start, end);
        } else if (type != null) {
            return transactionRepository.findByAccountIdAndType(accountId, type);
        } else if (start != null && end != null) {
            return transactionRepository.findByAccountIdAndTimestampBetween(accountId, start, end);
        } else {
            return transactionRepository.findByAccountId(accountId);
        }
    }
}
