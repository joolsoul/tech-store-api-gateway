package com.techstore.gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

    @Value("${services.auth-url}")
    private String authUrl;

    @Value("${services.catalog-url}")
    private String catalogUrl;

    @Value("${services.user-url}")
    private String userUrl;

    @Value("${services.order-url}")
    private String orderUrl;

    @Value("${services.recommendation-url}")
    private String recommendationUrl;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Auth Service
                .route("auth-service", r -> r
                        .path("/api/auth/**")
                        .uri(authUrl))

                // Catalog Service - Products
                .route("catalog-products", r -> r
                        .path("/api/products/**")
                        .uri(catalogUrl))

                // Catalog Service - Categories
                .route("catalog-categories", r -> r
                        .path("/api/categories/**")
                        .uri(catalogUrl))

                // User Service
                .route("user-service", r -> r
                        .path("/api/users/**")
                        .uri(userUrl))

                // Order Service
                .route("order-service", r -> r
                        .path("/api/orders/**")
                        .uri(orderUrl))

                // Recommendation Service
                .route("recommendation-service", r -> r
                        .path("/api/recommendations/**")
                        .uri(recommendationUrl))

                .build();
    }
}