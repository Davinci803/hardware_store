package org.example.hardwarestore.repository;

import org.example.hardwarestore.repository.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import org.example.hardwarestore.model.ProductType;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    Optional<ProductEntity> findBySerialNumber(String serialNumber);

    List<ProductEntity> findAllByType(ProductType type);
}
