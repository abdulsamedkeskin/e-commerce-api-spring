package com.sametkeskin.ecommerceapi.controller;


import com.sametkeskin.ecommerceapi.dto.AuthResponse;
import com.sametkeskin.ecommerceapi.model.User;
import com.sametkeskin.ecommerceapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> createUser(@RequestBody User user) {
        AuthResponse createdUser = authService.createUser(
                user.getUserName(),
                user.getUserSurname(),
                user.getUserEmail(),
                user.getUserPassword()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(@RequestBody User user) {
        AuthResponse authResponse = authService.loginUser(
                user.getUserEmail(),
                user.getUserPassword()
        );
        return ResponseEntity.status(HttpStatus.OK).body(authResponse);
    }
}
