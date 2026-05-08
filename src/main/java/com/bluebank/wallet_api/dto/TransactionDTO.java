package com.bluebank.wallet_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record TransactionDTO(

        BigDecimal value,
        @JsonProperty("payer") Long payerId,
        @JsonProperty("payee") Long payeeId )
{}
