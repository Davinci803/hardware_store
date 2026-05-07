package org.example.hardwarestore.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = CreateDesktopRequestDto.class, name = "DESKTOP"),
        @JsonSubTypes.Type(value = CreateLaptopRequestDto.class, name = "LAPTOP"),
        @JsonSubTypes.Type(value = CreateMonitorRequestDto.class, name = "MONITOR"),
        @JsonSubTypes.Type(value = CreateHardDriveRequestDto.class, name = "HARD_DRIVE")
})
public sealed interface CreateProductRequestDto permits CreateDesktopRequestDto,
        CreateLaptopRequestDto,
        CreateMonitorRequestDto,
        CreateHardDriveRequestDto {
}
