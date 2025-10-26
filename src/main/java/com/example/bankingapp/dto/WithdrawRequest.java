package com.example.bankingapp.dto;

import lombok.Data;

@Data
public class WithdrawRequest {
    private Long accountId;
    private Double amount;
}
