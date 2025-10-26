package com.example.bankingapp.controller;

import com.example.bankingapp.dto.DepositRequest;
import com.example.bankingapp.dto.TransferRequest;
import com.example.bankingapp.dto.WithdrawRequest;
import com.example.bankingapp.model.Transaction;
import com.example.bankingapp.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public Transaction deposit(@Valid @RequestBody DepositRequest depositRequest) {
        return transactionService.deposit(depositRequest.getAccountId(), depositRequest.getAmount());
    }

    @PostMapping("/withdraw")
    public Transaction withdraw(@Valid @RequestBody WithdrawRequest withdrawRequest) {
        return transactionService.withdraw(withdrawRequest.getAccountId(), withdrawRequest.getAmount());
    }

    @PostMapping("/transfer")
    public Transaction transfer(@Valid @RequestBody TransferRequest transferRequest) {
        return transactionService.transfer(transferRequest.getFromAccountId(), transferRequest.getToAccountId(), transferRequest.getAmount());
    }

    @GetMapping("/{accountId}")
    public List<Transaction> getTransactionHistory(@PathVariable Long accountId, @RequestParam(required = false) String type, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return transactionService.getTransactionHistory(accountId, type, start, end);
    }
}
