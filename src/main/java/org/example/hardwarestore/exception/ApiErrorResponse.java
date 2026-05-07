package org.example.hardwarestore.exception;

import java.time.Instant;
import java.util.List;

public record ApiErrorResponse(
        Instant timestamp,
        String correlationId,
        int status,
        String error,
        String code,
        String message,
        String path,
        List<String> details
) {
}
