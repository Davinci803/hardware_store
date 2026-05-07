package org.example.hardwarestore.dto;

public sealed interface ProductResponseDto permits DesktopResponseDto,
        LaptopResponseDto,
        MonitorResponseDto,
        HardDriveResponseDto {
}
