package org.example.hardwarestore.mapper;

import org.example.hardwarestore.dto.CreateDesktopRequestDto;
import org.example.hardwarestore.dto.CreateHardDriveRequestDto;
import org.example.hardwarestore.dto.CreateLaptopRequestDto;
import org.example.hardwarestore.dto.CreateMonitorRequestDto;
import org.example.hardwarestore.dto.CreateProductRequestDto;
import org.example.hardwarestore.dto.DesktopResponseDto;
import org.example.hardwarestore.dto.HardDriveResponseDto;
import org.example.hardwarestore.dto.LaptopResponseDto;
import org.example.hardwarestore.dto.MonitorResponseDto;
import org.example.hardwarestore.dto.ProductResponseDto;
import org.example.hardwarestore.model.DesktopComputer;
import org.example.hardwarestore.model.HardDrive;
import org.example.hardwarestore.model.Laptop;
import org.example.hardwarestore.model.Monitor;
import org.example.hardwarestore.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toProductEntity(CreateProductRequestDto dto) {
        if (dto instanceof CreateDesktopRequestDto desktop) {
            return new DesktopComputer(
                    null,
                    desktop.serialNumber(),
                    desktop.manufacturer(),
                    desktop.price(),
                    desktop.quantityInStock(),
                    desktop.formFactor()
            );
        }
        if (dto instanceof CreateLaptopRequestDto laptop) {
            return new Laptop(
                    null,
                    laptop.serialNumber(),
                    laptop.manufacturer(),
                    laptop.price(),
                    laptop.quantityInStock(),
                    laptop.screenSize()
            );
        }
        if (dto instanceof CreateMonitorRequestDto monitor) {
            return new Monitor(
                    null,
                    monitor.serialNumber(),
                    monitor.manufacturer(),
                    monitor.price(),
                    monitor.quantityInStock(),
                    monitor.diagonalInches()
            );
        }
        if (dto instanceof CreateHardDriveRequestDto hardDrive) {
            return new HardDrive(
                    null,
                    hardDrive.serialNumber(),
                    hardDrive.manufacturer(),
                    hardDrive.price(),
                    hardDrive.quantityInStock(),
                    hardDrive.capacityGb()
            );
        }
        throw new IllegalArgumentException("Unsupported request DTO type: " + dto.getClass().getName());
    }

    public ProductResponseDto toResponseDto(Product product) {
        if (product instanceof DesktopComputer desktop) {
            return new DesktopResponseDto(
                    desktop.getId(),
                    desktop.getSerialNumber(),
                    desktop.getManufacturer(),
                    desktop.getPrice(),
                    desktop.getQuantityInStock(),
                    desktop.getType(),
                    desktop.getFormFactor()
            );
        }
        if (product instanceof Laptop laptop) {
            return new LaptopResponseDto(
                    laptop.getId(),
                    laptop.getSerialNumber(),
                    laptop.getManufacturer(),
                    laptop.getPrice(),
                    laptop.getQuantityInStock(),
                    laptop.getType(),
                    laptop.getScreenSize()
            );
        }
        if (product instanceof Monitor monitor) {
            return new MonitorResponseDto(
                    monitor.getId(),
                    monitor.getSerialNumber(),
                    monitor.getManufacturer(),
                    monitor.getPrice(),
                    monitor.getQuantityInStock(),
                    monitor.getType(),
                    monitor.getDiagonalInches()
            );
        }
        if (product instanceof HardDrive hardDrive) {
            return new HardDriveResponseDto(
                    hardDrive.getId(),
                    hardDrive.getSerialNumber(),
                    hardDrive.getManufacturer(),
                    hardDrive.getPrice(),
                    hardDrive.getQuantityInStock(),
                    hardDrive.getType(),
                    hardDrive.getCapacityGb()
            );
        }
        throw new IllegalArgumentException("Unsupported product type: " + product.getClass().getName());
    }
}
