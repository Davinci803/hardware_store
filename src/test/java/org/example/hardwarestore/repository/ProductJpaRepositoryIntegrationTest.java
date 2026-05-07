package org.example.hardwarestore.repository;

import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.repository.entity.DesktopComputerEntity;
import org.example.hardwarestore.repository.entity.HardDriveEntity;
import org.example.hardwarestore.repository.entity.LaptopEntity;
import org.example.hardwarestore.repository.entity.MonitorEntity;
import org.example.hardwarestore.repository.entity.ProductEntity;
import org.example.hardwarestore.support.PostgresContainerSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ProductJpaRepositoryIntegrationTest extends PostgresContainerSupport {

    @Autowired
    private ProductJpaRepository productJpaRepository;

    @Test
    void shouldPersistAndLoadAllProductSubtypes() {
        DesktopComputerEntity desktop = new DesktopComputerEntity();
        desktop.setSerialNumber("DB-DESKTOP-001");
        desktop.setManufacturer("Lenovo");
        desktop.setPrice(BigDecimal.valueOf(1200));
        desktop.setQuantityInStock(5);
        desktop.setFormFactor(DesktopFormFactor.MONOBLOCK);

        LaptopEntity laptop = new LaptopEntity();
        laptop.setSerialNumber("DB-LAPTOP-001");
        laptop.setManufacturer("Dell");
        laptop.setPrice(BigDecimal.valueOf(1800));
        laptop.setQuantityInStock(3);
        laptop.setScreenSize(LaptopScreenSize.INCH_15);

        MonitorEntity monitor = new MonitorEntity();
        monitor.setSerialNumber("DB-MONITOR-001");
        monitor.setManufacturer("LG");
        monitor.setPrice(BigDecimal.valueOf(650));
        monitor.setQuantityInStock(7);
        monitor.setDiagonalInches(BigDecimal.valueOf(31.5));

        HardDriveEntity hardDrive = new HardDriveEntity();
        hardDrive.setSerialNumber("DB-HDD-001");
        hardDrive.setManufacturer("Seagate");
        hardDrive.setPrice(BigDecimal.valueOf(150));
        hardDrive.setQuantityInStock(15);
        hardDrive.setCapacityGb(2000);

        productJpaRepository.saveAll(List.of(desktop, laptop, monitor, hardDrive));

        List<ProductEntity> allProducts = productJpaRepository.findAll();
        assertEquals(4, allProducts.size());

        ProductEntity loadedDesktop = productJpaRepository.findBySerialNumber("DB-DESKTOP-001").orElseThrow();
        ProductEntity loadedLaptop = productJpaRepository.findBySerialNumber("DB-LAPTOP-001").orElseThrow();
        ProductEntity loadedMonitor = productJpaRepository.findBySerialNumber("DB-MONITOR-001").orElseThrow();
        ProductEntity loadedHardDrive = productJpaRepository.findBySerialNumber("DB-HDD-001").orElseThrow();

        assertInstanceOf(DesktopComputerEntity.class, loadedDesktop);
        assertInstanceOf(LaptopEntity.class, loadedLaptop);
        assertInstanceOf(MonitorEntity.class, loadedMonitor);
        assertInstanceOf(HardDriveEntity.class, loadedHardDrive);
    }

    @Test
    void shouldFindEntityBySerialNumber() {
        DesktopComputerEntity desktop = new DesktopComputerEntity();
        desktop.setSerialNumber("DB-DESKTOP-SEARCH-001");
        desktop.setManufacturer("HP");
        desktop.setPrice(BigDecimal.valueOf(1100));
        desktop.setQuantityInStock(2);
        desktop.setFormFactor(DesktopFormFactor.DESKTOP);
        productJpaRepository.save(desktop);

        var product = productJpaRepository.findBySerialNumber("DB-DESKTOP-SEARCH-001");

        assertTrue(product.isPresent());
        assertEquals("HP", product.get().getManufacturer());
    }
}
