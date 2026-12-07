package com.oo2.tpgrupalhito2grupo08.configuration;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Hito 3: API REST con Swagger",
                version = "v1",
                description = "Documentación de la API REST del proyecto"
        )
)
public class SwaggerConfig {
}
