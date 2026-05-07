package org.example.hardwarestore.dto;

public sealed interface CreateProductRequestDto permits CreateDesktopRequestDto,
        CreateLaptopRequestDto,
        CreateMonitorRequestDto,
        CreateHardDriveRequestDto {
}
