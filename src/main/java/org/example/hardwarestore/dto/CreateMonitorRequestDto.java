package org.example.hardwarestore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateMonitorRequestDto(
        @NotBlank String serialNumber,
        @NotBlank String manufacturer,
        @NotNull @DecimalMin(value = "0.01") BigDecimal price,
        @NotNull @Min(0) Integer quantityInStock,
        @NotNull @DecimalMin(value = "1.0") BigDecimal diagonalInches
) implements CreateProductRequestDto {
}
