package org.example.hardwarestore.service;

import org.example.hardwarestore.dto.CreateProductRequestDto;
import org.example.hardwarestore.dto.ProductResponseDto;
import org.example.hardwarestore.exception.ProductConflictException;
import org.example.hardwarestore.exception.ProductNotFoundException;
import org.example.hardwarestore.mapper.ProductEntityMapper;
import org.example.hardwarestore.mapper.ProductMapper;
import org.example.hardwarestore.model.Product;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.repository.ProductJpaRepository;
import org.example.hardwarestore.repository.entity.ProductEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductJpaRepository productJpaRepository;
    private final ProductMapper productMapper;
    private final ProductEntityMapper productEntityMapper;

    public ProductService(
            ProductJpaRepository productJpaRepository,
            ProductMapper productMapper,
            ProductEntityMapper productEntityMapper
    ) {
        this.productJpaRepository = productJpaRepository;
        this.productMapper = productMapper;
        this.productEntityMapper = productEntityMapper;
    }

    public ProductResponseDto createProduct(CreateProductRequestDto requestDto) {
        Product model = productMapper.toProductEntity(requestDto);
        ProductEntity entity = productEntityMapper.toEntity(model);
        log.info("Create product request: type={}, serialNumber={}", model.getType(), model.getSerialNumber());
        try {
            ProductEntity saved = productJpaRepository.save(entity);
            log.info("Product created: id={}, type={}", saved.getId(), saved.getType());
            return productMapper.toResponseDto(productEntityMapper.toModel(saved));
        } catch (DataIntegrityViolationException exception) {
            log.warn("Product create conflict: serialNumber={}", model.getSerialNumber());
            throw new ProductConflictException(model.getSerialNumber());
        }
    }

    public ProductResponseDto updateProduct(Long id, CreateProductRequestDto requestDto) {
        productJpaRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        Product model = productMapper.toProductEntity(requestDto);
        model.setId(id);
        ProductEntity entity = productEntityMapper.toEntity(model);
        log.info("Update product request: id={}, type={}", id, model.getType());

        try {
            ProductEntity saved = productJpaRepository.save(entity);
            log.info("Product updated: id={}, type={}", saved.getId(), saved.getType());
            return productMapper.toResponseDto(productEntityMapper.toModel(saved));
        } catch (DataIntegrityViolationException exception) {
            log.warn("Product update conflict: id={}, serialNumber={}", id, model.getSerialNumber());
            throw new ProductConflictException(model.getSerialNumber());
        }
    }

    public ProductResponseDto getProductById(Long id) {
        log.info("Get product by id: id={}", id);
        ProductEntity entity = productJpaRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return productMapper.toResponseDto(productEntityMapper.toModel(entity));
    }

    public List<ProductResponseDto> getProductsByType(ProductType type) {
        log.info("Get products by type: type={}", type);
        return productJpaRepository.findAllByType(type).stream()
                .map(productEntityMapper::toModel)
                .map(productMapper::toResponseDto)
                .toList();
    }

    public void deleteProduct(Long id) {
        log.info("Delete product request: id={}", id);
        if (!productJpaRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productJpaRepository.deleteById(id);
        log.info("Product deleted: id={}", id);
    }
}
