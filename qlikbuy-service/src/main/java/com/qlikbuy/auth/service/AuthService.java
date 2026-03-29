package com.qlikbuy.auth.service;

import com.qlikbuy.auth.dto.LoginRequest;
import com.qlikbuy.auth.dto.LoginResponse;
import com.qlikbuy.auth.dto.RefreshTokenRequest;
import com.qlikbuy.auth.entity.RefreshToken;
import com.qlikbuy.auth.entity.User;
import com.qlikbuy.auth.repository.RefreshTokenRepository;
import com.qlikbuy.auth.repository.UserRepository;
import com.qlikbuy.auth.config.JwtTokenProvider;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public LoginResponse register(com.qlikbuy.auth.dto.RegistrationRequest request) throws Exception {
        log.info("Attempting to register user with email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Email already exists: {}", request.getEmail());
            throw new Exception("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.USER);
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now().toString());
        user.setUpdatedAt(LocalDateTime.now().toString());

        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", request.getEmail());

        String accessToken = jwtTokenProvider.generateAccessToken(savedUser.getEmail(), savedUser.getRole().name());
        String refreshToken = jwtTokenProvider.generateRefreshToken(savedUser.getEmail());

        RefreshToken token = new RefreshToken();
        token.setUser(savedUser);
        token.setToken(refreshToken);
        token.setExpiryDate(LocalDateTime.now().plusDays(7));
        refreshTokenRepository.save(token);

        return buildLoginResponse(savedUser, accessToken, refreshToken);
    }

    @Transactional
    public LoginResponse login(LoginRequest loginRequest) throws Exception {
        log.info("Attempting to login user with email: {}", loginRequest.getEmail());

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new Exception("Invalid email or password"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
            log.warn("Invalid password for user: {}", loginRequest.getEmail());
            throw new Exception("Invalid email or password");
        }

        String accessToken = jwtTokenProvider.generateAccessToken(user.getEmail(), user.getRole().name());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getEmail());

        // Delete existing tokens for the user to avoid duplicate key issues
        refreshTokenRepository.deleteAllByUser(user);

        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setToken(refreshToken);
        token.setExpiryDate(LocalDateTime.now().plusDays(7));
        refreshTokenRepository.save(token);

        log.info("User logged in successfully: {}", loginRequest.getEmail());

        return buildLoginResponse(user, accessToken, refreshToken);
    }

    @Transactional
    public LoginResponse refreshAccessToken(RefreshTokenRequest request) throws Exception {
        log.info("Attempting to refresh access token");

        if (!jwtTokenProvider.validateToken(request.getRefreshToken())) {
            log.warn("Invalid refresh token");
            throw new Exception("Invalid or expired refresh token");
        }

        String email = jwtTokenProvider.getEmailFromToken(request.getRefreshToken());

        User user = userRepository.findByEmailAndIsActiveTrue(email)
                .orElseThrow(() -> new Exception("User not found"));

        RefreshToken refreshToken = refreshTokenRepository.findByUserAndToken(user, request.getRefreshToken())
                .orElseThrow(() -> new Exception("Refresh token not found"));

        if (!refreshToken.isValid()) {
            log.warn("Refresh token is revoked or expired");
            throw new Exception("Refresh token is revoked or expired");
        }

        String newAccessToken = jwtTokenProvider.generateAccessToken(user.getEmail(), user.getRole().name());

        log.info("Access token refreshed successfully for user: {}", email);

        return buildLoginResponse(user, newAccessToken, request.getRefreshToken());
    }

    private LoginResponse buildLoginResponse(User user, String accessToken, String refreshToken) {
        LoginResponse response = new LoginResponse();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);
        response.setTokenType("Bearer");
        response.setExpiresIn(jwtTokenProvider.getTokenExpiration() / 1000);

        LoginResponse.UserDTO userDTO = new LoginResponse.UserDTO();
        userDTO.setId(user.getId());
        userDTO.setEmail(user.getEmail());
        userDTO.setFirstName(user.getFirstName());
        userDTO.setLastName(user.getLastName());
        userDTO.setRole(user.getRole().name());
        response.setUser(userDTO);

        return response;
    }
}
