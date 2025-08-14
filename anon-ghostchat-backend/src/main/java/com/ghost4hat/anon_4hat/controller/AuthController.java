package com.ghost4hat.anon_4hat.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ghost4hat.anon_4hat.dto.LoginRequest;
import com.ghost4hat.anon_4hat.dto.LoginResponse;
import com.ghost4hat.anon_4hat.dto.UserCreateRequest;
import com.ghost4hat.anon_4hat.entity.User;
import com.ghost4hat.anon_4hat.errors.DataNotFoundException;
import com.ghost4hat.anon_4hat.repo.UserRepository;
import com.ghost4hat.anon_4hat.service.UserService;
import com.ghost4hat.anon_4hat.util.JwtUtil;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserCreateRequest userCreateRequest) {
        userService.createUser(userCreateRequest);
        return ResponseEntity.ok("user successfully created");
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Optional<User> optUser = userRepository.findByUsername(loginRequest.getUsername());
            if (optUser.isEmpty()) throw new DataNotFoundException("User not found");
            
            authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
            
            String token = jwtUtil.generateToken(optUser.get());
            return ResponseEntity.ok(new LoginResponse(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("user name or password is incorrect");
        }
    }
}
