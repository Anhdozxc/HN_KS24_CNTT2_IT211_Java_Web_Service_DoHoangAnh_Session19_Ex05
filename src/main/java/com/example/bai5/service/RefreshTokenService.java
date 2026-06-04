package com.example.bai5.service;

import com.example.bai5.entity.RefreshToken;
import com.example.bai5.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshTokenService(
            RefreshTokenRepository repository
    ) {
        this.repository = repository;
    }

    public RefreshToken createRefreshToken(
            Long userId
    ) {

        RefreshToken token =
                new RefreshToken();

        token.setUserId(userId);

        token.setToken(
                UUID.randomUUID().toString()
        );

        token.setExpiryDate(
                Instant.now().plus(
                        7,
                        ChronoUnit.DAYS
                )
        );

        token.setRevoked(false);

        return repository.save(token);
    }

    public boolean validateRefreshToken(
            String tokenValue
    ) {

        RefreshToken token =
                repository.findByToken(tokenValue)
                        .orElse(null);

        if (token == null) {
            return false;
        }

        if (token.isRevoked()) {
            return false;
        }

        return token.getExpiryDate()
                .isAfter(Instant.now());
    }

    public void revokeToken(
            String tokenValue
    ) {

        RefreshToken token =
                repository.findByToken(tokenValue)
                        .orElse(null);

        if (token != null) {

            token.setRevoked(true);

            repository.save(token);
        }
    }
}