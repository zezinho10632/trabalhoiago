package com.fastcut.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path baseUploadDir = Paths.get(System.getProperty("user.dir"), "uploads").toAbsolutePath();
        String location = baseUploadDir.toUri().toString();
        // Serve arquivos estáticos salvos em /uploads/** a partir do diretório local
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location)
                .setCachePeriod(3600);
    }
}