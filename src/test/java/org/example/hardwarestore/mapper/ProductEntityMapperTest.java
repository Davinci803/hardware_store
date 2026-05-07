package org.example.hardwarestore.mapper;

import org.example.hardwarestore.model.DesktopComputer;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.HardDrive;
import org.example.hardwarestore.model.Laptop;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.model.Monitor;
import org.example.hardwarestore.repository.entity.DesktopComputerEntity;
import org.example.hardwarestore.repository.entity.HardDriveEntity;
import org.example.hardwarestore.repository.entity.LaptopEntity;
import org.example.hardwarestore.repository.entity.MonitorEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class ProductEntityMapperTest {

    private final ProductEntityMapper mapper = new ProductEntityMapper();

    @Test
    void shouldMapDesktopModelToEntityAndBack() {
        DesktopComputer model = new DesktopComputer(1L, "SN1", "Lenovo", BigDecimal.valueOf(1000), 2, DesktopFormFactor.DESKTOP);

        DesktopComputerEntity entity = assertInstanceOf(DesktopComputerEntity.class, mapper.toEntity(model));
        assertEquals("SN1", entity.getSerialNumber());

        DesktopComputer mappedBack = assertInstanceOf(DesktopComputer.class, mapper.toModel(entity));
        assertEquals(DesktopFormFactor.DESKTOP, mappedBack.getFormFactor());
    }

    @Test
    void shouldMapLaptopModelToEntityAndBack() {
        Laptop model = new Laptop(2L, "SN2", "Dell", BigDecimal.valueOf(2000), 3, LaptopScreenSize.INCH_14);

        LaptopEntity entity = assertInstanceOf(LaptopEntity.class, mapper.toEntity(model));
        assertEquals(LaptopScreenSize.INCH_14, entity.getScreenSize());

        Laptop mappedBack = assertInstanceOf(Laptop.class, mapper.toModel(entity));
        assertEquals("Dell", mappedBack.getManufacturer());
    }

    @Test
    void shouldMapMonitorModelToEntityAndBack() {
        Monitor model = new Monitor(3L, "SN3", "LG", BigDecimal.valueOf(600), 4, BigDecimal.valueOf(27));

        MonitorEntity entity = assertInstanceOf(MonitorEntity.class, mapper.toEntity(model));
        assertEquals(BigDecimal.valueOf(27), entity.getDiagonalInches());

        Monitor mappedBack = assertInstanceOf(Monitor.class, mapper.toModel(entity));
        assertEquals("SN3", mappedBack.getSerialNumber());
    }

    @Test
    void shouldMapHardDriveModelToEntityAndBack() {
        HardDrive model = new HardDrive(4L, "SN4", "WD", BigDecimal.valueOf(140), 10, 2000);

        HardDriveEntity entity = assertInstanceOf(HardDriveEntity.class, mapper.toEntity(model));
        assertEquals(2000, entity.getCapacityGb());

        HardDrive mappedBack = assertInstanceOf(HardDrive.class, mapper.toModel(entity));
        assertEquals("WD", mappedBack.getManufacturer());
    }
}
