package ma.emi.ebank_backend.security;

import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Configuration
public class JwtConfig {

    // La clé vient de JWT_SECRET (variable d'environnement ou fichier .env), jamais du code.
    // Elle doit faire au moins 32 caractères : sinon l'application refuse de démarrer.
    @Bean
    public SecretKey jwtKey(@Value("${jwt.secret}") String secret) {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}
