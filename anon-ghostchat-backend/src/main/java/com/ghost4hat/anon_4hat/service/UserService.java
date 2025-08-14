package com.ghost4hat.anon_4hat.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ghost4hat.anon_4hat.dto.UserCreateRequest;
import com.ghost4hat.anon_4hat.entity.User;
import com.ghost4hat.anon_4hat.errors.DataAlreadyExistsException;
import com.ghost4hat.anon_4hat.repo.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void createUser(UserCreateRequest userCreateRequest) {
        userRepository.findByUsername(userCreateRequest.getUsername())
        .ifPresent(exp -> {
            throw new DataAlreadyExistsException("user already exists");
        });
        
        User user = new User();
        user.setUsername(userCreateRequest.getUsername());
        user.setPassword(passwordEncoder.encode(userCreateRequest.getPassword()));
        userRepository.save(user);
    }
}
