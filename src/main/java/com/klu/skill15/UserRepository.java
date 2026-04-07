package com.klu.skill15;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.skill15.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}