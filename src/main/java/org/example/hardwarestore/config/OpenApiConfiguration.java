package org.example.hardwarestore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI hardwareStoreOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hardware Store API")
                        .description("REST API for hardware store products management")
                        .version("v1")
                        .contact(new Contact().name("Hardware Store Team")))
                .addServersItem(new Server().url("http://localhost:8080").description("Local dev server"));
    }
}
