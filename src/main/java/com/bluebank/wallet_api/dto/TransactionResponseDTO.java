package com.bluebank.wallet_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDTO(
    Long id,
    BigDecimal amount,
    String payerName,
    String payeeName,
    LocalDateTime timestamp
) {}
