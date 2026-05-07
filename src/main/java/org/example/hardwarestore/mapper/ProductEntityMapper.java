package org.example.hardwarestore.mapper;

import org.example.hardwarestore.model.DesktopComputer;
import org.example.hardwarestore.model.HardDrive;
import org.example.hardwarestore.model.Laptop;
import org.example.hardwarestore.model.Monitor;
import org.example.hardwarestore.model.Product;
import org.example.hardwarestore.repository.entity.DesktopComputerEntity;
import org.example.hardwarestore.repository.entity.HardDriveEntity;
import org.example.hardwarestore.repository.entity.LaptopEntity;
import org.example.hardwarestore.repository.entity.MonitorEntity;
import org.example.hardwarestore.repository.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductEntityMapper {

    public ProductEntity toEntity(Product product) {
        if (product instanceof DesktopComputer desktop) {
            DesktopComputerEntity entity = new DesktopComputerEntity();
            entity.setId(desktop.getId());
            entity.setSerialNumber(desktop.getSerialNumber());
            entity.setManufacturer(desktop.getManufacturer());
            entity.setPrice(desktop.getPrice());
            entity.setQuantityInStock(desktop.getQuantityInStock());
            entity.setFormFactor(desktop.getFormFactor());
            return entity;
        }
        if (product instanceof Laptop laptop) {
            LaptopEntity entity = new LaptopEntity();
            entity.setId(laptop.getId());
            entity.setSerialNumber(laptop.getSerialNumber());
            entity.setManufacturer(laptop.getManufacturer());
            entity.setPrice(laptop.getPrice());
            entity.setQuantityInStock(laptop.getQuantityInStock());
            entity.setScreenSize(laptop.getScreenSize());
            return entity;
        }
        if (product instanceof Monitor monitor) {
            MonitorEntity entity = new MonitorEntity();
            entity.setId(monitor.getId());
            entity.setSerialNumber(monitor.getSerialNumber());
            entity.setManufacturer(monitor.getManufacturer());
            entity.setPrice(monitor.getPrice());
            entity.setQuantityInStock(monitor.getQuantityInStock());
            entity.setDiagonalInches(monitor.getDiagonalInches());
            return entity;
        }
        if (product instanceof HardDrive hardDrive) {
            HardDriveEntity entity = new HardDriveEntity();
            entity.setId(hardDrive.getId());
            entity.setSerialNumber(hardDrive.getSerialNumber());
            entity.setManufacturer(hardDrive.getManufacturer());
            entity.setPrice(hardDrive.getPrice());
            entity.setQuantityInStock(hardDrive.getQuantityInStock());
            entity.setCapacityGb(hardDrive.getCapacityGb());
            return entity;
        }
        throw new IllegalArgumentException("Unsupported product model: " + product.getClass().getName());
    }

    public Product toModel(ProductEntity entity) {
        if (entity instanceof DesktopComputerEntity desktop) {
            return new DesktopComputer(
                    desktop.getId(),
                    desktop.getSerialNumber(),
                    desktop.getManufacturer(),
                    desktop.getPrice(),
                    desktop.getQuantityInStock(),
                    desktop.getFormFactor()
            );
        }
        if (entity instanceof LaptopEntity laptop) {
            return new Laptop(
                    laptop.getId(),
                    laptop.getSerialNumber(),
                    laptop.getManufacturer(),
                    laptop.getPrice(),
                    laptop.getQuantityInStock(),
                    laptop.getScreenSize()
            );
        }
        if (entity instanceof MonitorEntity monitor) {
            return new Monitor(
                    monitor.getId(),
                    monitor.getSerialNumber(),
                    monitor.getManufacturer(),
                    monitor.getPrice(),
                    monitor.getQuantityInStock(),
                    monitor.getDiagonalInches()
            );
        }
        if (entity instanceof HardDriveEntity hardDrive) {
            return new HardDrive(
                    hardDrive.getId(),
                    hardDrive.getSerialNumber(),
                    hardDrive.getManufacturer(),
                    hardDrive.getPrice(),
                    hardDrive.getQuantityInStock(),
                    hardDrive.getCapacityGb()
            );
        }
        throw new IllegalArgumentException("Unsupported product entity: " + entity.getClass().getName());
    }
}
