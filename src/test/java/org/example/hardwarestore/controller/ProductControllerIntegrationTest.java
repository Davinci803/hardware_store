package org.example.hardwarestore.controller;

import org.example.hardwarestore.dto.DesktopResponseDto;
import org.example.hardwarestore.exception.ProductNotFoundException;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.observability.CorrelationIdFilter;
import org.example.hardwarestore.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ProductController.class)
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void shouldCreateProduct() throws Exception {
        DesktopResponseDto response = new DesktopResponseDto(
                1L,
                "SERIAL-CONTROLLER-1",
                "Lenovo",
                BigDecimal.valueOf(1500),
                3,
                ProductType.DESKTOP,
                DesktopFormFactor.DESKTOP
        );

        when(productService.createProduct(any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "type": "DESKTOP",
                                  "serialNumber": "SERIAL-CONTROLLER-1",
                                  "manufacturer": "Lenovo",
                                  "price": 1500,
                                  "quantityInStock": 3,
                                  "formFactor": "DESKTOP"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.serialNumber").value("SERIAL-CONTROLLER-1"))
                .andExpect(jsonPath("$.type").value("DESKTOP"))
                .andExpect(result -> {
                    String correlationId = result.getResponse().getHeader(CorrelationIdFilter.CORRELATION_ID_HEADER);
                    if (correlationId == null || correlationId.isBlank()) {
                        throw new AssertionError("Expected X-Correlation-Id header to be present");
                    }
                });
    }

    @Test
    void shouldGetProductsByType() throws Exception {
        DesktopResponseDto response = new DesktopResponseDto(
                2L,
                "SERIAL-CONTROLLER-2",
                "HP",
                BigDecimal.valueOf(900),
                9,
                ProductType.DESKTOP,
                DesktopFormFactor.NETTOP
        );
        when(productService.getProductsByType(ProductType.DESKTOP)).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/products")
                        .param("type", "DESKTOP"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].serialNumber").value("SERIAL-CONTROLLER-2"))
                .andExpect(jsonPath("$[0].formFactor").value("NETTOP"));
    }

    @Test
    void shouldReturnNotFoundOnDeleteMissingProduct() throws Exception {
        doThrow(new ProductNotFoundException(77L))
                .when(productService).deleteProduct(eq(77L));

        mockMvc.perform(delete("/api/v1/products/77"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("PRODUCT_NOT_FOUND"))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.path").value("/api/v1/products/77"))
                .andExpect(jsonPath("$.correlationId").isNotEmpty())
                .andExpect(result -> {
                    String correlationId = result.getResponse().getHeader(CorrelationIdFilter.CORRELATION_ID_HEADER);
                    if (correlationId == null || correlationId.isBlank()) {
                        throw new AssertionError("Expected X-Correlation-Id header to be present");
                    }
                });
    }

    @Test
    void shouldReturnValidationErrorForInvalidPayload() throws Exception {
        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "type": "DESKTOP",
                                  "serialNumber": "",
                                  "manufacturer": "",
                                  "price": 0,
                                  "quantityInStock": -1,
                                  "formFactor": "DESKTOP"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.details").isArray())
                .andExpect(jsonPath("$.correlationId").isNotEmpty());
    }

    @Test
    void shouldGetProductById() throws Exception {
        DesktopResponseDto response = new DesktopResponseDto(
                4L,
                "SERIAL-CONTROLLER-4",
                "Asus",
                BigDecimal.valueOf(1299),
                6,
                ProductType.DESKTOP,
                DesktopFormFactor.MONOBLOCK
        );
        when(productService.getProductById(4L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/products/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serialNumber").value("SERIAL-CONTROLLER-4"))
                .andExpect(jsonPath("$.type").value("DESKTOP"));
    }

    @Test
    void shouldUpdateProduct() throws Exception {
        DesktopResponseDto response = new DesktopResponseDto(
                5L,
                "SERIAL-CONTROLLER-5",
                "MSI",
                BigDecimal.valueOf(1700),
                2,
                ProductType.DESKTOP,
                DesktopFormFactor.DESKTOP
        );
        when(productService.updateProduct(eq(5L), any())).thenReturn(response);

        mockMvc.perform(put("/api/v1/products/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "type": "DESKTOP",
                                  "serialNumber": "SERIAL-CONTROLLER-5",
                                  "manufacturer": "MSI",
                                  "price": 1700,
                                  "quantityInStock": 2,
                                  "formFactor": "DESKTOP"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serialNumber").value("SERIAL-CONTROLLER-5"));
    }

    @Test
    void shouldDeleteProduct() throws Exception {
        mockMvc.perform(delete("/api/v1/products/6"))
                .andExpect(status().isNoContent());
    }
}
