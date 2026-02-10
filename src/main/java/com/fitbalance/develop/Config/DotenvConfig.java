package com.fitbalance.develop.Config;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
public class DotenvConfig {

    @PostConstruct
    public void init() {
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        // Cargar variables del .env en variables de entorno del sistema
        dotenv.entries().forEach(entry -> {
            if (System.getenv(entry.getKey()) == null) {
                // Solo establece si no existe ya
                System.setProperty(entry.getKey(), entry.getValue());
            }
        });
    }
}
