package com.codemx.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServerApplication.class, args);
    }

    @Bean
    public RouteLocator bankRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p-> p
                        .path("/sbank/accounts/**")
                        .filters(f-> f.rewritePath("/sbank/accounts/(?<segment>.*)", "/${segment}")
                                .circuitBreaker(config -> config.setName("accountsCircuitBreaker")
                                        .setFallbackUri("forward:/sbank/accounts")))
                        .uri("lb://ACCOUNT"))
                .route(p-> p
                        .path("/sbank/loans/**")
                        .filters(f-> f.rewritePath("/sbank/loans/(?<segment>.*)", "/${segment}"))
                        .uri("lb://LOAN"))
                .route(p-> p
                        .path("/sbank/cards/**")
                        .filters(f-> f.rewritePath("/sbank/cards/(?<segment>.*)", "/${segment}"))
                        .uri("lb://CARDS"))
                .build();

    }
}
