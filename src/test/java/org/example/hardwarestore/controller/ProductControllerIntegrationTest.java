package org.example.hardwarestore.controller;

import org.example.hardwarestore.dto.DesktopResponseDto;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.ProductType;
import org.example.hardwarestore.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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
                .andExpect(jsonPath("$.type").value("DESKTOP"));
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
        doThrow(new ResponseStatusException(NOT_FOUND, "Product not found"))
                .when(productService).deleteProduct(eq(77L));

        mockMvc.perform(delete("/api/v1/products/77"))
                .andExpect(status().isNotFound());
    }
}
