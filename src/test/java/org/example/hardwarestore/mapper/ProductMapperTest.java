package org.example.hardwarestore.mapper;

import org.example.hardwarestore.dto.CreateDesktopRequestDto;
import org.example.hardwarestore.dto.CreateHardDriveRequestDto;
import org.example.hardwarestore.dto.CreateLaptopRequestDto;
import org.example.hardwarestore.dto.CreateMonitorRequestDto;
import org.example.hardwarestore.dto.DesktopResponseDto;
import org.example.hardwarestore.dto.HardDriveResponseDto;
import org.example.hardwarestore.dto.LaptopResponseDto;
import org.example.hardwarestore.dto.MonitorResponseDto;
import org.example.hardwarestore.model.DesktopComputer;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.HardDrive;
import org.example.hardwarestore.model.Laptop;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.model.Monitor;
import org.example.hardwarestore.model.Product;
import org.example.hardwarestore.model.ProductType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class ProductMapperTest {

    private final ProductMapper mapper = new ProductMapper();

    @Test
    void shouldMapDesktopRequestToDesktopEntity() {
        CreateDesktopRequestDto dto = new CreateDesktopRequestDto(
                "SN-DESK-001",
                "Lenovo",
                BigDecimal.valueOf(1200),
                10,
                DesktopFormFactor.MONOBLOCK
        );

        Product product = mapper.toProductEntity(dto);

        DesktopComputer desktop = assertInstanceOf(DesktopComputer.class, product);
        assertEquals(ProductType.DESKTOP, desktop.getType());
        assertEquals("SN-DESK-001", desktop.getSerialNumber());
        assertEquals(DesktopFormFactor.MONOBLOCK, desktop.getFormFactor());
    }

    @Test
    void shouldMapLaptopRequestToLaptopEntity() {
        CreateLaptopRequestDto dto = new CreateLaptopRequestDto(
                "SN-LAP-001",
                "Dell",
                BigDecimal.valueOf(1600),
                5,
                LaptopScreenSize.INCH_15
        );

        Product product = mapper.toProductEntity(dto);

        Laptop laptop = assertInstanceOf(Laptop.class, product);
        assertEquals(ProductType.LAPTOP, laptop.getType());
        assertEquals("SN-LAP-001", laptop.getSerialNumber());
        assertEquals(LaptopScreenSize.INCH_15, laptop.getScreenSize());
    }

    @Test
    void shouldMapMonitorRequestToMonitorEntity() {
        CreateMonitorRequestDto dto = new CreateMonitorRequestDto(
                "SN-MON-001",
                "Samsung",
                BigDecimal.valueOf(400),
                8,
                BigDecimal.valueOf(27)
        );

        Product product = mapper.toProductEntity(dto);

        Monitor monitor = assertInstanceOf(Monitor.class, product);
        assertEquals(ProductType.MONITOR, monitor.getType());
        assertEquals("SN-MON-001", monitor.getSerialNumber());
        assertEquals(BigDecimal.valueOf(27), monitor.getDiagonalInches());
    }

    @Test
    void shouldMapHardDriveRequestToHardDriveEntity() {
        CreateHardDriveRequestDto dto = new CreateHardDriveRequestDto(
                "SN-HDD-001",
                "Seagate",
                BigDecimal.valueOf(110),
                20,
                2000
        );

        Product product = mapper.toProductEntity(dto);

        HardDrive hardDrive = assertInstanceOf(HardDrive.class, product);
        assertEquals(ProductType.HARD_DRIVE, hardDrive.getType());
        assertEquals("SN-HDD-001", hardDrive.getSerialNumber());
        assertEquals(2000, hardDrive.getCapacityGb());
    }

    @Test
    void shouldMapDesktopEntityToDesktopResponse() {
        DesktopComputer desktop = new DesktopComputer(
                101L,
                "SN-DESK-002",
                "HP",
                BigDecimal.valueOf(999),
                6,
                DesktopFormFactor.DESKTOP
        );

        DesktopResponseDto response = assertInstanceOf(DesktopResponseDto.class, mapper.toResponseDto(desktop));

        assertEquals(101L, response.id());
        assertEquals(ProductType.DESKTOP, response.type());
        assertEquals(DesktopFormFactor.DESKTOP, response.formFactor());
    }

    @Test
    void shouldMapLaptopEntityToLaptopResponse() {
        Laptop laptop = new Laptop(
                102L,
                "SN-LAP-002",
                "Asus",
                BigDecimal.valueOf(1450),
                4,
                LaptopScreenSize.INCH_14
        );

        LaptopResponseDto response = assertInstanceOf(LaptopResponseDto.class, mapper.toResponseDto(laptop));

        assertEquals(102L, response.id());
        assertEquals(ProductType.LAPTOP, response.type());
        assertEquals(LaptopScreenSize.INCH_14, response.screenSize());
    }

    @Test
    void shouldMapMonitorEntityToMonitorResponse() {
        Monitor monitor = new Monitor(
                103L,
                "SN-MON-002",
                "LG",
                BigDecimal.valueOf(550),
                9,
                BigDecimal.valueOf(31.5)
        );

        MonitorResponseDto response = assertInstanceOf(MonitorResponseDto.class, mapper.toResponseDto(monitor));

        assertEquals(103L, response.id());
        assertEquals(ProductType.MONITOR, response.type());
        assertEquals(BigDecimal.valueOf(31.5), response.diagonalInches());
    }

    @Test
    void shouldMapHardDriveEntityToHardDriveResponse() {
        HardDrive hardDrive = new HardDrive(
                104L,
                "SN-HDD-002",
                "WD",
                BigDecimal.valueOf(135),
                15,
                4000
        );

        HardDriveResponseDto response = assertInstanceOf(HardDriveResponseDto.class, mapper.toResponseDto(hardDrive));

        assertEquals(104L, response.id());
        assertEquals(ProductType.HARD_DRIVE, response.type());
        assertEquals(4000, response.capacityGb());
    }
}
