package org.example.hardwarestore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.hardwarestore.model.LaptopScreenSize;

import java.math.BigDecimal;

public record CreateLaptopRequestDto(
        @NotBlank String serialNumber,
        @NotBlank String manufacturer,
        @NotNull @DecimalMin(value = "0.01") BigDecimal price,
        @NotNull @Min(0) Integer quantityInStock,
        @NotNull LaptopScreenSize screenSize
) implements CreateProductRequestDto {
}
