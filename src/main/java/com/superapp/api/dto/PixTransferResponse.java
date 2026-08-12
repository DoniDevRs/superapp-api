package com.superapp.api.dto;

import java.math.BigDecimal;

public record PixTransferResponse(
        String transactionId,
        String status,
        Long recipientId,
        String recipientName,
        BigDecimal amount,
        BigDecimal remainingBalance
) {
}
