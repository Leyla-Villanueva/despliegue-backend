package mx.edu.utez.despliegue.utils;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI config(){
        return new OpenAPI().info(new Info()
                .title("API REST DESPLIEGUE")
                .description(" U4_02_DespliegueBackendAcordeon_VillanuevaLeyla")
                .version("V1.0")
        );
    }
}
