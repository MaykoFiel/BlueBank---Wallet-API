package com.bluebank.wallet_api.infra.security;

import org.springframework.beans.factory.annotation.Value;
import com.bluebank.wallet_api.model.User;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;


@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generateToken(User user) {
        try {
            com.auth0.jwt.algorithms.Algorithm algorithm = com.auth0.jwt.algorithms.Algorithm.HMAC256(secret);

            return com.auth0.jwt.JWT.create() // Forçando o uso da classe da Auth0
                    .withIssuer("bluebank-auth-api")
                    .withSubject(user.getEmail())
                    .withExpiresAt(gentExpirationDate())
                    .sign(algorithm);

        } catch (com.auth0.jwt.exceptions.JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar Token", exception);
        }
    }

    private Instant gentExpirationDate() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
    public String validateToken(String token) {
        try {
            com.auth0.jwt.algorithms.Algorithm algorithm = com.auth0.jwt.algorithms.Algorithm.HMAC256(secret);

            return com.auth0.jwt.JWT.require(algorithm)
                    .withIssuer("bluebank-auth-api")
                    .build()
                    .verify(token) // Verifica se o token foi alterado ou expirou
                    .getSubject(); // Se estiver ok, retorna o email do usuário

        } catch (com.auth0.jwt.exceptions.JWTVerificationException exception) {
            // Se o token for inválido ou expirado, retornamos vazio
            return "";
        }
    }
}
