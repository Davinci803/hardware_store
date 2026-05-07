package org.example.hardwarestore.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Laptop extends Product {

    private LaptopScreenSize screenSize;

    public Laptop() {
        setType(ProductType.LAPTOP);
    }

    public Laptop(
            Long id,
            String serialNumber,
            String manufacturer,
            BigDecimal price,
            Integer quantityInStock,
            LaptopScreenSize screenSize
    ) {
        super(id, serialNumber, manufacturer, price, quantityInStock, ProductType.LAPTOP);
        this.screenSize = screenSize;
    }

    public LaptopScreenSize getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(LaptopScreenSize screenSize) {
        this.screenSize = screenSize;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Laptop laptop)) {
            return false;
        }
        return super.equals(object) && screenSize == laptop.screenSize;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), screenSize);
    }
}
