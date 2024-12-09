package com.swifta.core.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi apiDocket() {
        return GroupedOpenApi.builder()
                .group("Event Management App")
                .pathsToMatch("/v1/**")
                .build();
    }

    @Bean
    public OpenAPI transportOpenAPI() {
        String securitySchemeName = "Authorization";
        return new OpenAPI()
                .security(List.of(new SecurityRequirement().addList(securitySchemeName)))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .in(SecurityScheme.In.HEADER)
                                .scheme("Bearer")
                                .bearerFormat("JWT")
                                .description("Get JWT token for the application by using the Login API")))
                .info(new Info().title("Event Management API")
                        .description("Event Management API REST documentation")
                        .contact(new Contact()
                                .name("Swifta Java Team")
                                .email("desilere@yahoo.com")
                                .url("swifta.com"))
                        .version("v0.0.1")
                        .license(new License().name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0")))
                /*.externalDocs(new ExternalDocumentation()
                        .description("SpringShop Wiki Documentation")
                        .url("https://springshop.wiki.github.org/docs"))*/;
    }
}