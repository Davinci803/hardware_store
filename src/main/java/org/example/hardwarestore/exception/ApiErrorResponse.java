package org.example.hardwarestore.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(description = "Unified API error response")
public record ApiErrorResponse(
        @Schema(description = "Error creation timestamp in UTC") Instant timestamp,
        @Schema(description = "Correlation ID propagated through request lifecycle", example = "c0b4db98-20f2-4af9-8f2f-8908cf9ff7d4")
        String correlationId,
        @Schema(description = "HTTP status code", example = "400")
        int status,
        @Schema(description = "HTTP status reason", example = "Bad Request")
        String error,
        @Schema(description = "Application-specific error code", example = "VALIDATION_ERROR")
        String code,
        @Schema(description = "Readable error message", example = "Request validation failed")
        String message,
        @Schema(description = "Request path where error occurred", example = "/api/v1/products")
        String path,
        @Schema(description = "Optional list of validation or parse details")
        List<String> details
) {
}
