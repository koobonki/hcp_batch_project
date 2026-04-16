package com.example.batchproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI batchProjectOpenApi() {
        // Swagger UI 화면에 보일 API 기본 정보를 설정합니다.
        return new OpenAPI()
                .info(new Info()
                        .title("Batch Project API")
                        .version("v1")
                        .description("Spring Batch + MyBatis + Oracle 예제 API"));
    }
}
