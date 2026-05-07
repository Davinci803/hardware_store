package org.example.hardwarestore.service;

import org.example.hardwarestore.dto.CreateProductRequestDto;
import org.example.hardwarestore.dto.ProductResponseDto;
import org.example.hardwarestore.mapper.ProductEntityMapper;
import org.example.hardwarestore.mapper.ProductMapper;
import org.example.hardwarestore.model.Product;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.repository.ProductJpaRepository;
import org.example.hardwarestore.repository.entity.ProductEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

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
        try {
            ProductEntity saved = productJpaRepository.save(entity);
            return productMapper.toResponseDto(productEntityMapper.toModel(saved));
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product with given serial number already exists");
        }
    }

    public ProductResponseDto updateProduct(Long id, CreateProductRequestDto requestDto) {
        productJpaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        Product model = productMapper.toProductEntity(requestDto);
        model.setId(id);
        ProductEntity entity = productEntityMapper.toEntity(model);

        try {
            ProductEntity saved = productJpaRepository.save(entity);
            return productMapper.toResponseDto(productEntityMapper.toModel(saved));
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid product update request");
        }
    }

    public ProductResponseDto getProductById(Long id) {
        ProductEntity entity = productJpaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        return productMapper.toResponseDto(productEntityMapper.toModel(entity));
    }

    public List<ProductResponseDto> getProductsByType(ProductType type) {
        return productJpaRepository.findAllByType(type).stream()
                .map(productEntityMapper::toModel)
                .map(productMapper::toResponseDto)
                .toList();
    }

    public void deleteProduct(Long id) {
        if (!productJpaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        productJpaRepository.deleteById(id);
    }
}
