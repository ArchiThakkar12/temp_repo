package com.example.bankingapp.service;

import com.example.bankingapp.model.Account;
import com.example.bankingapp.model.Transaction;
import com.example.bankingapp.repository.AccountRepository;
import com.example.bankingapp.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class TransactionServiceTest {

    @InjectMocks
    private TransactionService transactionService;

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testDeposit() {
        Account account = new Account();
        account.setId(1L);
        account.setBalance(100.0);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Transaction transaction = transactionService.deposit(1L, 50.0);

        assertEquals(150.0, account.getBalance());
        assertEquals("DEPOSIT", transaction.getType());
        assertEquals(50.0, transaction.getAmount());
    }

    @Test
    public void testWithdraw() {
        Account account = new Account();
        account.setId(1L);
        account.setBalance(100.0);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Transaction transaction = transactionService.withdraw(1L, 50.0);

        assertEquals(50.0, account.getBalance());
        assertEquals("WITHDRAWAL", transaction.getType());
        assertEquals(50.0, transaction.getAmount());
    }

    @Test
    public void testWithdrawInsufficientFunds() {
        Account account = new Account();
        account.setId(1L);
        account.setBalance(100.0);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        assertThrows(RuntimeException.class, () -> transactionService.withdraw(1L, 150.0));
    }

    @Test
    public void testTransfer() {
        Account fromAccount = new Account();
        fromAccount.setId(1L);
        fromAccount.setBalance(100.0);

        Account toAccount = new Account();
        toAccount.setId(2L);
        toAccount.setBalance(50.0);

        when(accountRepository.findById(1L)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(toAccount));

        transactionService.transfer(1L, 2L, 25.0);

        assertEquals(75.0, fromAccount.getBalance());
        assertEquals(75.0, toAccount.getBalance());
    }
}
