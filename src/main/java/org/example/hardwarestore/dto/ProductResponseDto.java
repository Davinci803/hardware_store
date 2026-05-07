package org.example.hardwarestore.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.swagger.v3.oas.annotations.media.Schema;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = DesktopResponseDto.class, name = "DESKTOP"),
        @JsonSubTypes.Type(value = LaptopResponseDto.class, name = "LAPTOP"),
        @JsonSubTypes.Type(value = MonitorResponseDto.class, name = "MONITOR"),
        @JsonSubTypes.Type(value = HardDriveResponseDto.class, name = "HARD_DRIVE")
})
@Schema(
        oneOf = {
                DesktopResponseDto.class,
                LaptopResponseDto.class,
                MonitorResponseDto.class,
                HardDriveResponseDto.class
        }
)
public sealed interface ProductResponseDto permits DesktopResponseDto,
        LaptopResponseDto,
        MonitorResponseDto,
        HardDriveResponseDto {
}
