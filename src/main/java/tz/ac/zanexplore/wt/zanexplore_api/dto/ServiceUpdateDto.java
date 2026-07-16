package tz.ac.zanexplore.wt.zanexplore_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ServiceUpdateDto(

        @NotNull(message = "providerId is required")
        Integer providerId,

        @NotBlank(message = "category is required")
        String category,

        @NotNull(message = "price is required")
        @DecimalMin(value = "0.01", message = "price must be greater than 0")
        BigDecimal price
) {}
