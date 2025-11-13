package com.devsenior.producto_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(info = @Info(title = "API de Productos DEVSENIOR", description = "Conjunto de servicios destinados a realizar operaciones basicas sobre productos", version = "v1"), servers = {
        @Server(url = "${server.servlet.context-path}", description = "Generate server url")
})
@Configuration
public class OpenApiConfig {
}
