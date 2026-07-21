package com.jira.api.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.jira.api.exception.InvalidTokenException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private final Algorithm algorithm;

    public JwtService(@Value("${jwt.secret}") String secret) {
        this.algorithm = Algorithm.HMAC256(secret);
    }

    public String signToken(Long userId) {
        return JWT.create()
                .withClaim("sub", userId)
                .withExpiresAt(new Date(System.currentTimeMillis() + 180L * 24 * 60 * 60 * 1000))
                .sign(algorithm);
    }

    public Long verifyToken(String token) {
        try {
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            return jwt.getClaim("sub").asLong();
        } catch (Exception e) {
            throw new InvalidTokenException();
        }
    }
}
