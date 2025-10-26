package com.example.bankingapp.controller;

import com.example.bankingapp.dto.DepositRequest;
import com.example.bankingapp.dto.TransferRequest;
import com.example.bankingapp.dto.WithdrawRequest;
import com.example.bankingapp.model.Transaction;
import com.example.bankingapp.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public Transaction deposit(@RequestBody DepositRequest depositRequest) {
        return transactionService.deposit(depositRequest.getAccountId(), depositRequest.getAmount());
    }

    @PostMapping("/withdraw")
    public Transaction withdraw(@RequestBody WithdrawRequest withdrawRequest) {
        return transactionService.withdraw(withdrawRequest.getAccountId(), withdrawRequest.getAmount());
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody TransferRequest transferRequest) {
        return transactionService.transfer(transferRequest.getFromAccountId(), transferRequest.getToAccountId(), transferRequest.getAmount());
    }
}
