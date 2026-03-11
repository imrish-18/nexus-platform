package com.nexus.api.gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtValidator {

    private static final String SECRET =
            "mysecretkeymysecretkeymysecretkeymysecretkey";

    private SecretKey key() {
        return Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(SECRET));
    }

    public Claims validate(String token) {

        return Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
