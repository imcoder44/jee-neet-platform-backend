package com.competition.platform.user.controller;

import com.competition.platform.user.dto.LoginRequest;
import com.competition.platform.user.dto.LoginResponse;
import com.competition.platform.user.entity.User;
import com.competition.platform.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager; // <-- IMPORT
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; // <-- IMPORT
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired // <-- INJECT AUTH MANAGER HERE
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userService.register(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // --- UPDATE THE LOGIN ENDPOINT LOGIC ---
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {
        // Step 1: Authenticate the user.
        // This will use the AuthenticationProvider we configured.
        // If credentials are bad, it will throw an exception.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        // Step 2: If authentication is successful, generate the token.
        // We pass the email from the original request to the service.
        LoginResponse response = userService.generateLoginToken(loginRequest.getEmail());

        return ResponseEntity.ok(response);
    }
}