package org.example.hardwarestore.dto;

import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.model.ProductType;

import java.math.BigDecimal;

public record LaptopResponseDto(
        Long id,
        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantityInStock,
        ProductType type,
        LaptopScreenSize screenSize
) implements ProductResponseDto {
}
