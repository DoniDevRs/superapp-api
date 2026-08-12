package com.superapp.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PixTransferRequest(

        @NotNull(message = "recipientId e obrigatorio")
        Long recipientId,

        @NotNull(message = "amount e obrigatorio")
        @Positive(message = "amount deve ser maior que zero")
        BigDecimal amount
) {
}
