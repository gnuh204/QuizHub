package com.example.Quiz.Hub.service.Auth;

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

    public String registerUser(RegisterRequest req) {

        // Kiểm tra username trùng
        if (userRepository.existsByUsername(req.getUsername())) {
            return "❌ Username already exists!";
        }

        // Kiểm tra email trùng
        if (userRepository.existsByEmail(req.getEmail())) {
            return "❌ Email already in use!";
        }

        // Tạo user mới
        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("user");
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);

        return "✅ User registered successfully!";
    }
    public String login(LoginRequest req) {
        var userOpt = userRepository.findByUsernameOrEmail(req.getUsernameOrEmail(), req.getUsernameOrEmail());

        if (userOpt.isEmpty()) {
            return "❌ User not found!";
        }

        User user = userOpt.get();

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return "❌ Invalid password!";
        }

        return "✅ Login successful for user: " + user.getUsername();
    }


}
