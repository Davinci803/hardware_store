package org.example.hardwarestore.dto;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
public sealed interface ProductResponseDto permits DesktopResponseDto,
        LaptopResponseDto,
        MonitorResponseDto,
        HardDriveResponseDto {
}
