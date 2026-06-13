package org.example.hospitalmanagementsystem.config;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EnvConfig {
    static {
        try {
            // Try to load from .env file (local development)
            Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
            
            String dbUrl = dotenv.get("DB_URL");
            String dbUsername = dotenv.get("DB_USERNAME");
            String dbPassword = dotenv.get("DB_PASSWORD");
            
            // Set system properties if .env values exist
            if (dbUrl != null) System.setProperty("DB_URL", dbUrl);
            if (dbUsername != null) System.setProperty("DB_USERNAME", dbUsername);
            if (dbPassword != null) System.setProperty("DB_PASSWORD", dbPassword);
            
        } catch (Exception e) {
           
            System.out.println("Info: .env file not found, using environment variables");
        }
    }
}
