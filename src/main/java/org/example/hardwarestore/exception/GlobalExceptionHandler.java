package org.example.hardwarestore.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import jakarta.servlet.http.HttpServletRequest;
import org.example.hardwarestore.observability.CorrelationIdFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ApiException.class)
    public org.springframework.http.ResponseEntity<ApiErrorResponse> handleApiException(
            ApiException exception,
            HttpServletRequest request
    ) {
        String correlationId = correlationId(request);
        log.warn(
                "Business error handled: code={}, status={}, path={}, correlationId={}",
                exception.getCode(),
                exception.getStatus().value(),
                request.getRequestURI(),
                correlationId
        );
        return org.springframework.http.ResponseEntity.status(exception.getStatus())
                .body(new ApiErrorResponse(
                        Instant.now(),
                        correlationId,
                        exception.getStatus().value(),
                        exception.getStatus().getReasonPhrase(),
                        exception.getCode(),
                        exception.getMessage(),
                        request.getRequestURI(),
                        List.of()
                ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public org.springframework.http.ResponseEntity<ApiErrorResponse> handleValidationException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {
        String correlationId = correlationId(request);
        List<String> details = exception.getBindingResult().getFieldErrors().stream()
                .map(this::toReadableFieldError)
                .toList();
        log.warn(
                "Validation error handled: path={}, violations={}, correlationId={}",
                request.getRequestURI(),
                details.size(),
                correlationId
        );

        return org.springframework.http.ResponseEntity.badRequest()
                .body(new ApiErrorResponse(
                        Instant.now(),
                        correlationId,
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "VALIDATION_ERROR",
                        "Request validation failed",
                        request.getRequestURI(),
                        details
                ));
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public org.springframework.http.ResponseEntity<ApiErrorResponse> handlePayloadParseException(
            Exception exception,
            HttpServletRequest request
    ) {
        String correlationId = correlationId(request);
        String detail = "Malformed request payload";
        Throwable cause = exception.getCause();
        if (cause instanceof InvalidFormatException invalidFormatException && !invalidFormatException.getPath().isEmpty()) {
            detail = "Invalid value for field: " + invalidFormatException.getPath().getFirst().getFieldName();
        }
        log.warn(
                "Request parse error handled: path={}, detail={}, correlationId={}",
                request.getRequestURI(),
                detail,
                correlationId
        );

        return org.springframework.http.ResponseEntity.badRequest()
                .body(new ApiErrorResponse(
                        Instant.now(),
                        correlationId,
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        "REQUEST_PARSE_ERROR",
                        "Unable to parse request",
                        request.getRequestURI(),
                        List.of(detail)
                ));
    }

    @ExceptionHandler(Exception.class)
    public org.springframework.http.ResponseEntity<ApiErrorResponse> handleUnhandledException(
            Exception exception,
            HttpServletRequest request
    ) {
        String correlationId = correlationId(request);
        log.error(
                "Unhandled error: path={}, correlationId={}",
                request.getRequestURI(),
                correlationId,
                exception
        );
        return org.springframework.http.ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiErrorResponse(
                        Instant.now(),
                        correlationId,
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        "INTERNAL_ERROR",
                        "Unexpected server error",
                        request.getRequestURI(),
                        List.of()
                ));
    }

    private String toReadableFieldError(FieldError fieldError) {
        return fieldError.getField() + ": " + fieldError.getDefaultMessage();
    }

    private String correlationId(HttpServletRequest request) {
        Object correlationId = request.getAttribute(CorrelationIdFilter.CORRELATION_ID_ATTRIBUTE);
        return correlationId == null ? "N/A" : correlationId.toString();
    }
}
