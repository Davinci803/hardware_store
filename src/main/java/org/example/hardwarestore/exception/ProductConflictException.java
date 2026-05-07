package org.example.hardwarestore.exception;

import org.springframework.http.HttpStatus;

public class ProductConflictException extends ApiException {

    public ProductConflictException(String serialNumber) {
        super(
                "PRODUCT_CONFLICT",
                HttpStatus.CONFLICT,
                "Product with serial number '" + serialNumber + "' already exists"
        );
    }
}
