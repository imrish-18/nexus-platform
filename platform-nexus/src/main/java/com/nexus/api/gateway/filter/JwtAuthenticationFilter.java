package com.nexus.api.gateway.filter;

import com.nexus.api.gateway.security.JwtValidator;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        implements GlobalFilter {

    private final JwtValidator validator;

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String path =
                exchange.getRequest()
                        .getURI().getPath();

        if (path.startsWith("/auth"))
            return chain.filter(exchange);

        String header =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst(HttpHeaders.AUTHORIZATION);

        if(header == null)
            return Mono.error(
                    new RuntimeException("Missing Token"));

        Claims claims =
                validator.validate(header.substring(7));

        ServerHttpRequest request =
                exchange.getRequest()
                        .mutate()
                        .header("X-User",
                                claims.getSubject())
                        .header("X-Roles",
                                claims.get("roles").toString())
                        .build();

        return chain.filter(
                exchange.mutate()
                        .request(request)
                        .build());
    }
}
