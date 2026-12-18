package com.betrybe.agrix.ebytr.staff.docs;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type OpenAPI config.
 */
@Configuration
public class OpenApiConfig {

  /**
   * Api OpenAPI.
   *
   * @return the OpenAPI
   */
  @Bean
  OpenAPI api() {
    return new OpenAPI()
            .info(new Info()
                    .title("Agrix API")
                    .version("1.0.0")
                    .description("API REST para gerenciamento de fazendas, plantações e fertilizantes, desenvolvida com Java, Spring Boot, Spring Data JPA, H2, MySQL e Swagger/OpenAPI"))
            .components(new Components()
                    .addSecuritySchemes("bearerAuth",
                            new SecurityScheme()
                                    .type(SecurityScheme.Type.HTTP)
                                    .scheme("bearer")
                                    .bearerFormat("JWT")))
            .addSecurityItem(
                    new SecurityRequirement().addList("bearerAuth")
            );
  }
}
