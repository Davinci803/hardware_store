package org.example.hardwarestore.service;

import org.example.hardwarestore.dto.CreateDesktopRequestDto;
import org.example.hardwarestore.dto.CreateLaptopRequestDto;
import org.example.hardwarestore.dto.ProductResponseDto;
import org.example.hardwarestore.exception.ProductConflictException;
import org.example.hardwarestore.exception.ProductNotFoundException;
import org.example.hardwarestore.mapper.ProductEntityMapper;
import org.example.hardwarestore.mapper.ProductMapper;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.repository.ProductJpaRepository;
import org.example.hardwarestore.repository.entity.DesktopComputerEntity;
import org.example.hardwarestore.repository.entity.LaptopEntity;
import org.example.hardwarestore.repository.entity.ProductEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductJpaRepository productJpaRepository;

    @Spy
    private ProductMapper productMapper;

    @Spy
    private ProductEntityMapper productEntityMapper;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProduct() {
        CreateDesktopRequestDto request = new CreateDesktopRequestDto(
                "SERIAL-100",
                "Lenovo",
                BigDecimal.valueOf(1200),
                4,
                DesktopFormFactor.DESKTOP
        );

        DesktopComputerEntity savedEntity = new DesktopComputerEntity();
        savedEntity.setId(10L);
        savedEntity.setSerialNumber("SERIAL-100");
        savedEntity.setManufacturer("Lenovo");
        savedEntity.setPrice(BigDecimal.valueOf(1200));
        savedEntity.setQuantityInStock(4);
        savedEntity.setFormFactor(DesktopFormFactor.DESKTOP);

        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(savedEntity);

        ProductResponseDto response = productService.createProduct(request);

        assertEquals("SERIAL-100", ((org.example.hardwarestore.dto.DesktopResponseDto) response).serialNumber());
        verify(productJpaRepository).save(any(ProductEntity.class));
    }

    @Test
    void shouldGetProductsByType() {
        DesktopComputerEntity entity = new DesktopComputerEntity();
        entity.setId(11L);
        entity.setSerialNumber("SERIAL-101");
        entity.setManufacturer("HP");
        entity.setPrice(BigDecimal.valueOf(999));
        entity.setQuantityInStock(7);
        entity.setFormFactor(DesktopFormFactor.MONOBLOCK);

        when(productJpaRepository.findAllByType(ProductType.DESKTOP)).thenReturn(List.of(entity));

        List<ProductResponseDto> result = productService.getProductsByType(ProductType.DESKTOP);

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void shouldThrowNotFoundWhenGetByIdMissing() {
        when(productJpaRepository.findById(404L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.getProductById(404L));
    }

    @Test
    void shouldDeleteProductWhenExists() {
        when(productJpaRepository.existsById(5L)).thenReturn(true);
        doNothing().when(productJpaRepository).deleteById(5L);

        productService.deleteProduct(5L);

        verify(productJpaRepository).deleteById(5L);
    }

    @Test
    void shouldUpdateProduct() {
        CreateLaptopRequestDto request = new CreateLaptopRequestDto(
                "SERIAL-UPD-001",
                "Dell",
                BigDecimal.valueOf(1800),
                3,
                LaptopScreenSize.INCH_15
        );

        LaptopEntity existing = new LaptopEntity();
        existing.setId(15L);
        when(productJpaRepository.findById(15L)).thenReturn(Optional.of(existing));

        LaptopEntity saved = new LaptopEntity();
        saved.setId(15L);
        saved.setSerialNumber("SERIAL-UPD-001");
        saved.setManufacturer("Dell");
        saved.setPrice(BigDecimal.valueOf(1800));
        saved.setQuantityInStock(3);
        saved.setScreenSize(LaptopScreenSize.INCH_15);
        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(saved);

        ProductResponseDto result = productService.updateProduct(15L, request);

        assertEquals("SERIAL-UPD-001", ((org.example.hardwarestore.dto.LaptopResponseDto) result).serialNumber());
    }

    @Test
    void shouldThrowConflictWhenCreateHasDuplicateSerial() {
        CreateDesktopRequestDto request = new CreateDesktopRequestDto(
                "SERIAL-DUP-001",
                "Lenovo",
                BigDecimal.valueOf(999),
                1,
                DesktopFormFactor.NETTOP
        );

        doThrow(new org.springframework.dao.DataIntegrityViolationException("duplicate"))
                .when(productJpaRepository).save(any(ProductEntity.class));

        assertThrows(ProductConflictException.class, () -> productService.createProduct(request));
    }

    @Test
    void shouldThrowNotFoundWhenDeleteMissing() {
        when(productJpaRepository.existsById(999L)).thenReturn(false);

        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct(999L));
    }

    @Test
    void shouldGetProductByIdWhenExists() {
        DesktopComputerEntity entity = new DesktopComputerEntity();
        entity.setId(25L);
        entity.setSerialNumber("SERIAL-ID-001");
        entity.setManufacturer("HP");
        entity.setPrice(BigDecimal.valueOf(1200));
        entity.setQuantityInStock(2);
        entity.setFormFactor(DesktopFormFactor.DESKTOP);
        when(productJpaRepository.findById(25L)).thenReturn(Optional.of(entity));

        ProductResponseDto result = productService.getProductById(25L);

        assertEquals("SERIAL-ID-001", ((org.example.hardwarestore.dto.DesktopResponseDto) result).serialNumber());
    }
}
