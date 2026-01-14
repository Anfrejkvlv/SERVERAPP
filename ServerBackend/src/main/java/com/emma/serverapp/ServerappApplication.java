package com.emma.serverapp;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.repository.ServerRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;
import java.util.Collections;

import static com.emma.serverapp.enumeration.Status.*;

@SpringBootApplication
public class ServerappApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerappApplication.class, args);
    }

    @Bean
    CommandLineRunner run(ServerRepository repo) {
        return args -> {
            repo.save(new Server(null,"Linux Ubuntu", "192.168.32.1", "Personal PC","16G", SERVER_UP,"http://localhost:8088/server/image/server1.png"));
            repo.save(new Server(null,"Linux Fedora", "192.168.192.4", "Dell tower","64G", SERVER_DOWN,"http://localhost:8088/server/image/server2.png"));
            repo.save(new Server(null,"MS 2008", "127.0.0.1", "Web Server","45G", SERVER_UP,"http://localhost:8088/server/image/server3.png"));
            repo.save(new Server(null,"Red Hat Ent", "192.168.1.23", "Mail Server","32G", SERVER_UP,"http://localhost:8088/server/image/server4.png"));
        };
    }

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource urlBasedCorsConfigurationSource = new UrlBasedCorsConfigurationSource();
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.setAllowCredentials(true);
        corsConfiguration.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
        corsConfiguration.setAllowedHeaders(Arrays.asList("Origin", "Access-Control-Allow-Origin", "Content-Type",
                "Accept", "Jwt-Token", "Authorization", "Origin, Accept", "X-Requested-With",
                "Access-Control-Request-Method", "Access-Control-Request-Headers"));
        corsConfiguration.setExposedHeaders(Arrays.asList("Origin", "Content-Type", "Accept", "Jwt-Token", "Authorization",
                "Access-Control-Allow-Origin", "Access-Control-Allow-Origin", "Access-Control-Allow-Credentials"));
        corsConfiguration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        urlBasedCorsConfigurationSource.registerCorsConfiguration( "/**", corsConfiguration);
        return new CorsFilter(urlBasedCorsConfigurationSource);
    }
}
