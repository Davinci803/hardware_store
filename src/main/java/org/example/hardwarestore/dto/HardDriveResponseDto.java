package org.example.hardwarestore.dto;

import org.example.hardwarestore.model.ProductType;

import java.math.BigDecimal;

public record HardDriveResponseDto(
        Long id,
        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantityInStock,
        ProductType type,
        Integer capacityGb
) implements ProductResponseDto {
}
