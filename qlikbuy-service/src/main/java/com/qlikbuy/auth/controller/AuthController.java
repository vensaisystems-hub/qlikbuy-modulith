package com.qlikbuy.auth.controller;

import com.qlikbuy.auth.dto.ApiResponse;
import com.qlikbuy.auth.dto.LoginRequest;
import com.qlikbuy.auth.dto.LoginResponse;
import com.qlikbuy.auth.dto.RefreshTokenRequest;
import com.qlikbuy.auth.service.AuthService;
import com.qlikbuy.auth.config.JwtTokenProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<LoginResponse>> register(@Valid @RequestBody com.qlikbuy.auth.dto.RegistrationRequest registrationRequest) {
        try {
            log.info("Registration attempt for user: {}", registrationRequest.getEmail());
            LoginResponse response = authService.register(registrationRequest);
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(true, "Registration successful", response);
            log.info("Registration successful for user: {}", registrationRequest.getEmail());
            return ResponseEntity.ok(apiResponse);
        } catch (Exception e) {
            log.error("Registration failed: {}", e.getMessage());
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(false, "Registration failed: " + e.getMessage(), null);
            return ResponseEntity.status(400).body(apiResponse);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            log.info("Login attempt for user: {}", loginRequest.getEmail());
            LoginResponse response = authService.login(loginRequest);
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(true, "Login successful", response);
            log.info("Login successful for user: {}", loginRequest.getEmail());
            return ResponseEntity.ok(apiResponse);
        } catch (Exception e) {
            log.error("Login failed: {}", e.getMessage());
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(false, "Login failed: " + e.getMessage(), null);
            return ResponseEntity.status(401).body(apiResponse);
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<LoginResponse>> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        try {
            log.info("Attempting to refresh access token");
            LoginResponse response = authService.refreshAccessToken(request);
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(true, "Token refreshed successfully", response);
            return ResponseEntity.ok(apiResponse);
        } catch (Exception e) {
            log.error("Token refresh failed: {}", e.getMessage());
            ApiResponse<LoginResponse> apiResponse = new ApiResponse<>(false, "Token refresh failed: " + e.getMessage(), null);
            return ResponseEntity.status(401).body(apiResponse);
        }
    }

    @GetMapping("/validate")
    public ResponseEntity<ApiResponse<Object>> validateToken(@RequestHeader("Authorization") String authHeader) {
        try {
            log.info("Token validation request received");
            String token = authHeader.replace("Bearer ", "");
            if (!jwtTokenProvider.validateToken(token)) {
                ApiResponse<Object> apiResponse = new ApiResponse<>(false, "Token is invalid or expired", null);
                return ResponseEntity.status(401).body(apiResponse);
            }
            String email = jwtTokenProvider.getEmailFromToken(token);
            String role = jwtTokenProvider.getRoleFromToken(token);
            ApiResponse<Object> apiResponse = new ApiResponse<>(true, "Token is valid", new java.util.HashMap<String, String>() {{
                put("email", email);
                put("role", role);
            }});
            return ResponseEntity.ok(apiResponse);
        } catch (Exception e) {
            log.error("Token validation failed: {}", e.getMessage());
            ApiResponse<Object> apiResponse = new ApiResponse<>(false, "Token validation failed: " + e.getMessage(), null);
            return ResponseEntity.status(401).body(apiResponse);
        }
    }
}
