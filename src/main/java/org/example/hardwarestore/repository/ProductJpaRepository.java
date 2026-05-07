package org.example.hardwarestore.repository;

import org.example.hardwarestore.repository.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    Optional<ProductEntity> findBySerialNumber(String serialNumber);
}
