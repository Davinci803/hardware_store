package org.example.hardwarestore.dto;

import org.example.hardwarestore.model.ProductType;

import java.math.BigDecimal;

public record MonitorResponseDto(
        Long id,
        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantityInStock,
        ProductType type,
        BigDecimal diagonalInches
) implements ProductResponseDto {
}
