package com.fm.movies_api.security;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Component
public class PublicKeyProvider {

    @Value("${auth.public-key-url}")
    private String publicKeyUrl;

    private volatile PublicKey publicKey;
    private final RestClient rest = RestClient.create();

    @PostConstruct
    public void init() {
        String pem = rest.get()
                .uri(publicKeyUrl)
                .retrieve()
                .body(String.class);

        this.publicKey = parsePemToPublicKey(pem);
    }

    public PublicKey getPublicKey() {
        return this.publicKey;
    }

    private PublicKey parsePemToPublicKey(String pem) {
        String normalized = pem
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");
        byte[] der = Base64.getDecoder().decode(normalized);
        try {
            X509EncodedKeySpec spec = new X509EncodedKeySpec(der);
            KeyFactory kf = KeyFactory.getInstance("RSA");
            return kf.generatePublic(spec);
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao carregar chave pública PEM", e);
        }
    }
}

