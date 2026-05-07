package org.example.hardwarestore.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import org.example.hardwarestore.model.ProductType;

import java.math.BigDecimal;

@Entity
@Table(name = "monitors")
@PrimaryKeyJoinColumn(name = "id")
public class MonitorEntity extends ProductEntity {

    @Column(name = "diagonal_inches", nullable = false, precision = 5, scale = 2)
    private BigDecimal diagonalInches;

    public MonitorEntity() {
        setType(ProductType.MONITOR);
    }

    public BigDecimal getDiagonalInches() {
        return diagonalInches;
    }

    public void setDiagonalInches(BigDecimal diagonalInches) {
        this.diagonalInches = diagonalInches;
    }
}
