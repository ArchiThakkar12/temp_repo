package com.example.bankingapp.dto;

import lombok.Data;

@Data
public class DepositRequest {
    private Long accountId;
    private Double amount;
}
