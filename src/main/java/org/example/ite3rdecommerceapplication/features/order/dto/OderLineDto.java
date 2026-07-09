package org.example.ite3rdecommerceapplication.features.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OderLineDto(
        @NotBlank(message = "Code is required")
        String code,
        @Positive
        @NotNull(message = "QTY is required")
        Integer qty,

        BigDecimal unitPrice
) {
}
