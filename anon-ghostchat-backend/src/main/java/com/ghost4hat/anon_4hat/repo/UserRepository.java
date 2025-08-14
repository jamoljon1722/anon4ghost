package com.ghost4hat.anon_4hat.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ghost4hat.anon_4hat.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
