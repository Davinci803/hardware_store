package org.example.hardwarestore.model;

import java.math.BigDecimal;
import java.util.Objects;

public class HardDrive extends Product {

    private Integer capacityGb;

    public HardDrive() {
        setType(ProductType.HARD_DRIVE);
    }

    public HardDrive(
            Long id,
            String serialNumber,
            String manufacturer,
            BigDecimal price,
            Integer quantityInStock,
            Integer capacityGb
    ) {
        super(id, serialNumber, manufacturer, price, quantityInStock, ProductType.HARD_DRIVE);
        this.capacityGb = capacityGb;
    }

    public Integer getCapacityGb() {
        return capacityGb;
    }

    public void setCapacityGb(Integer capacityGb) {
        this.capacityGb = capacityGb;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof HardDrive hardDrive)) {
            return false;
        }
        return super.equals(object) && Objects.equals(capacityGb, hardDrive.capacityGb);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), capacityGb);
    }
}
