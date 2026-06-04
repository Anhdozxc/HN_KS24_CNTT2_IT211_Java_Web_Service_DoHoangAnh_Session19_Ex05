package com.example.bai5.controller;

import com.example.bai5.service.RefreshTokenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService service;

    public AuthController(
            RefreshTokenService service
    ) {
        this.service = service;
    }

    @PostMapping("/refresh")
    public ResponseEntity<String> refresh(
            @RequestParam String refreshToken
    ) {

        if (!service.validateRefreshToken(
                refreshToken
        )) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Refresh Token không hợp lệ");
        }

        return ResponseEntity.ok(
                "Cấp Access Token mới thành công"
        );
    }

    @PostMapping("/revoke")
    public String revoke(
            @RequestParam String refreshToken
    ) {

        service.revokeToken(
                refreshToken
        );

        return "Thu hồi thành công";
    }
}