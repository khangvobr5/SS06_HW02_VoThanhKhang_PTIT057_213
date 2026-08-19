package com.example.aitool.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TransferRequest(
    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tài khoản nguồn (Source Account Number)")
    String sourceAccount,

    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tài khoản đích (Destination Account Number)")
    String targetAccount,

    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tiền cần chuyển khoản (Amount to transfer)")
    Double amount
) {}
