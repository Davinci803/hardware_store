package org.example.hardwarestore.dto;

import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.ProductType;

import java.math.BigDecimal;

public record DesktopResponseDto(
        Long id,
        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantityInStock,
        ProductType type,
        DesktopFormFactor formFactor
) implements ProductResponseDto {
}
