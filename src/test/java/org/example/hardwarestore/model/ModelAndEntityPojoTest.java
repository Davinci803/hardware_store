package org.example.hardwarestore.model;

import org.example.hardwarestore.dto.PingResponseDto;
import org.example.hardwarestore.repository.entity.HardDriveEntity;
import org.example.hardwarestore.repository.entity.LaptopEntity;
import org.example.hardwarestore.repository.entity.MonitorEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ModelAndEntityPojoTest {

    @Test
    void shouldWorkWithProductSettersAndGetters() {
        DesktopComputer desktop = new DesktopComputer();
        desktop.setId(100L);
        desktop.setSerialNumber("SN-100");
        desktop.setManufacturer("Lenovo");
        desktop.setPrice(BigDecimal.valueOf(1550));
        desktop.setQuantityInStock(5);
        desktop.setType(ProductType.DESKTOP);
        desktop.setFormFactor(DesktopFormFactor.MONOBLOCK);

        assertEquals(100L, desktop.getId());
        assertEquals("SN-100", desktop.getSerialNumber());
        assertEquals("Lenovo", desktop.getManufacturer());
        assertEquals(ProductType.DESKTOP, desktop.getType());
        assertEquals(DesktopFormFactor.MONOBLOCK, desktop.getFormFactor());
    }

    @Test
    void shouldCompareModelEqualityAndHashcode() {
        Monitor left = new Monitor(1L, "SN-M", "LG", BigDecimal.valueOf(499), 2, BigDecimal.valueOf(24));
        Monitor right = new Monitor(1L, "SN-M", "LG", BigDecimal.valueOf(499), 2, BigDecimal.valueOf(24));
        HardDrive different = new HardDrive(1L, "SN-H", "WD", BigDecimal.valueOf(150), 6, 1000);

        assertEquals(left, right);
        assertEquals(left.hashCode(), right.hashCode());
        assertNotEquals(left, different);
    }

    @Test
    void shouldCoverLaptopAndHardDrivePojoBranches() {
        Laptop laptop = new Laptop();
        laptop.setScreenSize(LaptopScreenSize.INCH_17);
        laptop.setSerialNumber("SN-L");

        HardDrive hardDrive = new HardDrive();
        hardDrive.setCapacityGb(4000);
        hardDrive.setSerialNumber("SN-H");

        assertEquals(LaptopScreenSize.INCH_17, laptop.getScreenSize());
        assertEquals(4000, hardDrive.getCapacityGb());
        assertNotEquals(laptop, hardDrive);
    }

    @Test
    void shouldCoverRepositoryEntityPojoClasses() {
        LaptopEntity laptopEntity = new LaptopEntity();
        laptopEntity.setScreenSize(LaptopScreenSize.INCH_13);
        laptopEntity.setSerialNumber("E-LAP");

        MonitorEntity monitorEntity = new MonitorEntity();
        monitorEntity.setDiagonalInches(BigDecimal.valueOf(32));
        monitorEntity.setSerialNumber("E-MON");

        HardDriveEntity hardDriveEntity = new HardDriveEntity();
        hardDriveEntity.setCapacityGb(3000);
        hardDriveEntity.setSerialNumber("E-HDD");

        assertEquals(LaptopScreenSize.INCH_13, laptopEntity.getScreenSize());
        assertEquals(BigDecimal.valueOf(32), monitorEntity.getDiagonalInches());
        assertEquals(3000, hardDriveEntity.getCapacityGb());
    }

    @Test
    void shouldCoverPingResponseRecord() {
        PingResponseDto dto = new PingResponseDto("ok");
        assertEquals("ok", dto.status());
    }
}
