package com.fm.movies_api.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.JWTVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.interfaces.RSAPublicKey;

@Service
public class JwtVerifierService {

    private final JWTVerifier verifier;

    public JwtVerifierService(PublicKeyProvider keyProvider,
                              @Value("${jwt.issuer}") String expectedIssuer,
                              @Value("${jwt.audience}") String expectedAudience) {
        Algorithm alg = Algorithm.RSA256((RSAPublicKey) keyProvider.getPublicKey(), null);
        this.verifier = JWT.require(alg)
                .withIssuer(expectedIssuer)
                .withAudience(expectedAudience)
                .build();
    }

    public com.auth0.jwt.interfaces.DecodedJWT verify(String token) {
        return verifier.verify(token);
    }
}
