package com.example.carrental.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record CarPriceResponse(
        @Schema(description = "Car ID", example = "4")
        Long carId,

        @Schema(description = "Daily rental price in KZT", example = "20000")
        BigDecimal dailyPriceKzt,

        @Schema(
                description = "Daily rental price in USD. Null when the exchange rate is unavailable.",
                example = "40.00"
        )
        BigDecimal dailyPriceUsd,

        @Schema(
                description = "Whether the exchange rate was successfully obtained",
                example = "true"
        )
        boolean exchangeRateAvailable
) {
}