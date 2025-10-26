package com.example.bankingapp.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransferRequest {
    @NotNull(message = "From Account ID cannot be null")
    private Long fromAccountId;
    @NotNull(message = "To Account ID cannot be null")
    private Long toAccountId;
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    private Double amount;
}
