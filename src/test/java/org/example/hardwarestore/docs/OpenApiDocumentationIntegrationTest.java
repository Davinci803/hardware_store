package org.example.hardwarestore.docs;

import org.example.hardwarestore.repository.ProductJpaRepository;
import org.example.hardwarestore.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.autoconfigure.exclude="
                + "org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,"
                + "org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration,"
                + "org.springframework.boot.autoconfigure.flyway.FlywayAutoConfiguration"
})
@AutoConfigureMockMvc
class OpenApiDocumentationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @MockBean
    private ProductJpaRepository productJpaRepository;

    @Test
    void shouldExposeOpenApiDocs() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("\"openapi\"")))
                .andExpect(content().string(containsString("\"/api/v1/products\"")))
                .andExpect(content().string(containsString("\"/api/v1/system/ping\"")));
    }

    @Test
    void shouldContainProductSchemasAndErrorSchemaInDocs() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("\"CreateDesktopRequestDto\"")))
                .andExpect(content().string(containsString("\"CreateLaptopRequestDto\"")))
                .andExpect(content().string(containsString("\"CreateMonitorRequestDto\"")))
                .andExpect(content().string(containsString("\"CreateHardDriveRequestDto\"")))
                .andExpect(content().string(containsString("\"DesktopResponseDto\"")))
                .andExpect(content().string(containsString("\"LaptopResponseDto\"")))
                .andExpect(content().string(containsString("\"MonitorResponseDto\"")))
                .andExpect(content().string(containsString("\"HardDriveResponseDto\"")))
                .andExpect(content().string(containsString("\"ApiErrorResponse\"")))
                .andExpect(content().string(containsString("\"409\"")))
                .andExpect(content().string(containsString("\"404\"")))
                .andExpect(content().string(containsString("\"400\"")));
    }
}
