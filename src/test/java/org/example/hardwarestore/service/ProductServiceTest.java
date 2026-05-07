package org.example.hardwarestore.service;

import org.example.hardwarestore.dto.CreateDesktopRequestDto;
import org.example.hardwarestore.dto.ProductResponseDto;
import org.example.hardwarestore.exception.ProductNotFoundException;
import org.example.hardwarestore.mapper.ProductEntityMapper;
import org.example.hardwarestore.mapper.ProductMapper;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.repository.ProductJpaRepository;
import org.example.hardwarestore.repository.entity.DesktopComputerEntity;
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
}
