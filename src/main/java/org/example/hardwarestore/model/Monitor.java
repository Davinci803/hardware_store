package org.example.hardwarestore.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Monitor extends Product {

    private BigDecimal diagonalInches;

    public Monitor() {
        setType(ProductType.MONITOR);
    }

    public Monitor(
            Long id,
            String serialNumber,
            String manufacturer,
            BigDecimal price,
            Integer quantityInStock,
            BigDecimal diagonalInches
    ) {
        super(id, serialNumber, manufacturer, price, quantityInStock, ProductType.MONITOR);
        this.diagonalInches = diagonalInches;
    }

    public BigDecimal getDiagonalInches() {
        return diagonalInches;
    }

    public void setDiagonalInches(BigDecimal diagonalInches) {
        this.diagonalInches = diagonalInches;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Monitor monitor)) {
            return false;
        }
        return super.equals(object) && Objects.equals(diagonalInches, monitor.diagonalInches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), diagonalInches);
    }
}
