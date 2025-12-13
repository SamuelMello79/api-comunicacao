package com.luizalebs.comunicacao_api.infraestructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DocConfig {
    @Bean
    public OpenAPI springDoc() {
        return new OpenAPI()
                .info(new Info()
                        .title("Comunicação API")
                        .description("Aplicação Spring responsável por realizar comunicação de diferentes maneiras com o usuário")
                        .version("0.0.1"));
    }
}
