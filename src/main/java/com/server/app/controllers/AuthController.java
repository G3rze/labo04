package com.server.app.controllers;

import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.app.config.JsonWebToken;
import com.server.app.dto.auth.AuthResponse;
import com.server.app.dto.auth.LoginDto;
import com.server.app.dto.auth.PasswordUpdateDto;
import com.server.app.dto.auth.PermissionResponse;
import com.server.app.dto.auth.ProfileUpdateDto;
import com.server.app.dto.auth.RoleResponse;
import com.server.app.dto.auth.SignUpDto;
import com.server.app.dto.auth.UserResponse;
import com.server.app.entities.Permission;
import com.server.app.entities.User;
import com.server.app.services.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JsonWebToken jsonWebToken;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginDto dto) {
        User user = userService.login(dto.getUsername(), dto.getPassword());
        String token = jsonWebToken.createToken(user);
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .data(mapToUserResponse(user))
                .build());
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignUpDto dto) {
        User user = userService.signUp(dto);
        String token = jsonWebToken.createToken(user);
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .data(mapToUserResponse(user))
                .build());
    }

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> profile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(mapToUserResponse(user));
    }

    @PutMapping("/update/profile")
    public ResponseEntity<AuthResponse> updateProfile(
            @AuthenticationPrincipal User principal,
            @Valid @RequestBody ProfileUpdateDto dto) {
        User user = userService.updateProfile(principal.getId(), dto);
        String token = jsonWebToken.createToken(user);
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token)
                .data(mapToUserResponse(user))
                .build());
    }

    @PutMapping("/update/password")
    public ResponseEntity<UserResponse> updatePassword(
            @AuthenticationPrincipal User principal,
            @Valid @RequestBody PasswordUpdateDto dto) {
        User user = userService.updatePassword(principal.getId(), dto);
        return ResponseEntity.ok(mapToUserResponse(user));
    }

    private UserResponse mapToUserResponse(User user) {
        RoleResponse roleResponse = null;
        if (user.getRole() != null) {
            roleResponse = RoleResponse.builder()
                    .id(user.getRole().getId())
                    .name(user.getRole().getName())
                    .permissions(user.getRole().getPermissions() != null ?
                            user.getRole().getPermissions().stream()
                                    .map(p -> PermissionResponse.builder()
                                            .id(p.getId())
                                            .path(p.getPath())
                                            .method(p.getMethod())
                                            .build())
                                    .collect(Collectors.toSet()) : null)
                    .build();
        }

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .name(user.getName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .role(roleResponse)
                .build();
    }
}