package com.example.demo.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * CONFIGURACIÓN DE SWAGGER (OpenAPI 3) + JWT
 *
 * Esta clase configura Swagger para:
 * ✔ Documentar automáticamente todos los endpoints.
 * ✔ Mostrar Swagger UI en http://localhost:8080/swagger-ui.html
 * ✔ Usar JWT con el botón "Authorize".
 * ✔ Aplicar autenticación SOLO en los endpoints donde se indique con @SecurityRequirement.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()

                // ❗️ NO aplica seguridad a todos los endpoints por defecto
                // Solo se activará donde se utilice @SecurityRequirement(name = "BearerAuth")

                .components(new Components().addSecuritySchemes("BearerAuth",
                        new SecurityScheme()
                                .name("Authorization")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                ))

                // ✅ Información general de la API
                .info(new Info()
                        .title("API Demo con JWT y Swagger")
                        .version("1.0.0")
                        .description("Documentación de ejemplo usando Spring Boot + Swagger + JWT")
                        .contact(new Contact()
                                .name("Nicolas Cordero")
                                .email("nicolas.cordero@gse.com.co")
                                .url("https://github.com/nicolascorderodev")
                        )
                        .license(new License()
                                .name("Licencia-nicolascorderodev")
                                .url("https://opensource.org/licencia-nicolascorderodev")
                        )
                )

                // 🌍 Servidores disponibles
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Servidor local"),
                        new Server().url("https://qa-gse.com").description("Servidor QA")
                ));
    }
}