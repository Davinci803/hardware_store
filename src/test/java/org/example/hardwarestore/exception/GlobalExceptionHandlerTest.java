package org.example.hardwarestore.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.example.hardwarestore.observability.CorrelationIdFilter;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.mock.http.MockHttpInputMessage;
import org.springframework.mock.web.MockHttpServletRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldBuildUnifiedErrorForBusinessException() {
        HttpServletRequest request = request("/api/v1/products/42");
        ApiException exception = new ProductNotFoundException(42L);

        ResponseEntity<ApiErrorResponse> response = handler.handleApiException(exception, request);

        assertEquals(HttpStatus.NOT_FOUND.value(), response.getStatusCode().value());
        assertEquals("PRODUCT_NOT_FOUND", response.getBody().code());
        assertEquals("/api/v1/products/42", response.getBody().path());
        assertEquals("test-cid", response.getBody().correlationId());
    }

    @Test
    void shouldBuildUnifiedErrorForParseException() {
        HttpServletRequest request = request("/api/v1/products");
        HttpMessageNotReadableException exception = new HttpMessageNotReadableException(
                "Malformed JSON",
                new MockHttpInputMessage(new byte[0])
        );

        ResponseEntity<ApiErrorResponse> response = handler.handlePayloadParseException(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatusCode().value());
        assertEquals("REQUEST_PARSE_ERROR", response.getBody().code());
        assertEquals(List.of("Malformed request payload"), response.getBody().details());
        assertEquals("test-cid", response.getBody().correlationId());
    }

    @Test
    void shouldBuildUnifiedErrorForUnhandledException() {
        HttpServletRequest request = request("/api/v1/products");
        RuntimeException exception = new RuntimeException("boom");

        ResponseEntity<ApiErrorResponse> response = handler.handleUnhandledException(exception, request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), response.getStatusCode().value());
        assertEquals("INTERNAL_ERROR", response.getBody().code());
        assertEquals("Unexpected server error", response.getBody().message());
        assertEquals("test-cid", response.getBody().correlationId());
    }

    private HttpServletRequest request(String path) {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI(path);
        request.setAttribute(CorrelationIdFilter.CORRELATION_ID_ATTRIBUTE, "test-cid");
        return request;
    }
}
