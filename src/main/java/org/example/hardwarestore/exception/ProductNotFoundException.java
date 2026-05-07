package org.example.hardwarestore.exception;

import org.springframework.http.HttpStatus;

public class ProductNotFoundException extends ApiException {

    public ProductNotFoundException(Long id) {
        super("PRODUCT_NOT_FOUND", HttpStatus.NOT_FOUND, "Product with id=" + id + " not found");
    }
}
