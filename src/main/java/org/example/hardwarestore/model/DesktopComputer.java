package org.example.hardwarestore.model;

import java.math.BigDecimal;
import java.util.Objects;

public class DesktopComputer extends Product {

    private DesktopFormFactor formFactor;

    public DesktopComputer() {
        setType(ProductType.DESKTOP);
    }

    public DesktopComputer(
            Long id,
            String serialNumber,
            String manufacturer,
            BigDecimal price,
            Integer quantityInStock,
            DesktopFormFactor formFactor
    ) {
        super(id, serialNumber, manufacturer, price, quantityInStock, ProductType.DESKTOP);
        this.formFactor = formFactor;
    }

    public DesktopFormFactor getFormFactor() {
        return formFactor;
    }

    public void setFormFactor(DesktopFormFactor formFactor) {
        this.formFactor = formFactor;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof DesktopComputer that)) {
            return false;
        }
        return super.equals(object) && formFactor == that.formFactor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), formFactor);
    }
}
