package com.klu.skill15;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.klu.skill15.User;
import com.klu.skill15.UserRepository;

@SpringBootApplication
public class JwtRoleAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(JwtRoleAuthApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "ADMIN"));
            }

            if (userRepository.findByUsername("employee").isEmpty()) {
                userRepository.save(new User("employee", passwordEncoder.encode("emp123"), "EMPLOYEE"));
            }
        };
    }
}