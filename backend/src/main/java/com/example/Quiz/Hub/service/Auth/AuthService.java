package com.example.Quiz.Hub.service.Auth;

import com.example.Quiz.Hub.exception.Auth.AuthenticationException;
import com.example.Quiz.Hub.exception.Auth.RegistrationException;
import com.example.Quiz.Hub.model.User;
import com.example.Quiz.Hub.payload.request.Auth.RegisterRequest;
import com.example.Quiz.Hub.payload.request.Auth.LoginRequest;
import com.example.Quiz.Hub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

     public User registerUser(RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new RegistrationException("Username already exists!");
        }
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RegistrationException("Email already in use!");
        }
        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("user");
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
    public User login(LoginRequest req) {
        User user = userRepository.findByUsernameOrEmail(req.getUsernameOrEmail(), req.getUsernameOrEmail())
                .orElseThrow(() -> new AuthenticationException("Invalid username/email or password."));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new AuthenticationException("Invalid username/email or password.");
        }
        return user;
    }

   

}
