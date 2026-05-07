package org.example.hardwarestore.model;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class Product {

    private Long id;
    private String serialNumber;
    private String manufacturer;
    private BigDecimal price;
    private Integer quantityInStock;
    private ProductType type;

    protected Product() {
    }

    protected Product(
            Long id,
            String serialNumber,
            String manufacturer,
            BigDecimal price,
            Integer quantityInStock,
            ProductType type
    ) {
        this.id = id;
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.price = price;
        this.quantityInStock = quantityInStock;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantityInStock() {
        return quantityInStock;
    }

    public ProductType getType() {
        return type;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setQuantityInStock(Integer quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Product product)) {
            return false;
        }
        return Objects.equals(id, product.id)
                && Objects.equals(serialNumber, product.serialNumber)
                && Objects.equals(manufacturer, product.manufacturer)
                && Objects.equals(price, product.price)
                && Objects.equals(quantityInStock, product.quantityInStock)
                && type == product.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, serialNumber, manufacturer, price, quantityInStock, type);
    }
}
