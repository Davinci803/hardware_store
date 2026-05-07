package org.example.hardwarestore.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import org.example.hardwarestore.model.LaptopScreenSize;
import org.example.hardwarestore.model.ProductType;

@Entity
@Table(name = "laptops")
@PrimaryKeyJoinColumn(name = "id")
public class LaptopEntity extends ProductEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "screen_size", nullable = false)
    private LaptopScreenSize screenSize;

    public LaptopEntity() {
        setType(ProductType.LAPTOP);
    }

    public LaptopScreenSize getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(LaptopScreenSize screenSize) {
        this.screenSize = screenSize;
    }
}
