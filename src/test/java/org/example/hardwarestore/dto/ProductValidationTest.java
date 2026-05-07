package org.example.hardwarestore.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductValidationTest {

    private static final Validator VALIDATOR =
            Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void shouldFailDesktopValidationWhenManufacturerBlank() {
        CreateDesktopRequestDto dto = new CreateDesktopRequestDto(
                "SN-D-001",
                " ",
                BigDecimal.valueOf(999),
                3,
                DesktopFormFactor.NETTOP
        );

        assertFalse(VALIDATOR.validate(dto).isEmpty());
    }

    @Test
    void shouldFailLaptopValidationWhenScreenSizeIsMissing() {
        CreateLaptopRequestDto dto = new CreateLaptopRequestDto(
                "SN-L-001",
                "Acer",
                BigDecimal.valueOf(1399),
                5,
                null
        );

        assertFalse(VALIDATOR.validate(dto).isEmpty());
    }

    @Test
    void shouldFailMonitorValidationWhenDiagonalNotPositive() {
        CreateMonitorRequestDto dto = new CreateMonitorRequestDto(
                "SN-M-001",
                "BenQ",
                BigDecimal.valueOf(299),
                5,
                BigDecimal.ZERO
        );

        assertFalse(VALIDATOR.validate(dto).isEmpty());
    }

    @Test
    void shouldFailHardDriveValidationWhenCapacityNotPositive() {
        CreateHardDriveRequestDto dto = new CreateHardDriveRequestDto(
                "SN-H-001",
                "Kingston",
                BigDecimal.valueOf(149),
                5,
                0
        );

        assertFalse(VALIDATOR.validate(dto).isEmpty());
    }

    @Test
    void shouldPassValidationForValidLaptopRequest() {
        CreateLaptopRequestDto dto = new CreateLaptopRequestDto(
                "SN-L-VALID-001",
                "MSI",
                BigDecimal.valueOf(1899),
                2,
                LaptopScreenSize.INCH_17
        );

        assertTrue(VALIDATOR.validate(dto).isEmpty());
    }
}
