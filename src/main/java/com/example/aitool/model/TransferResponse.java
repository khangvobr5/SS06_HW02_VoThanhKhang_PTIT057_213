package com.example.aitool.model;

public record TransferResponse(
    String status,
    String message,
    String transactionId
) {}
