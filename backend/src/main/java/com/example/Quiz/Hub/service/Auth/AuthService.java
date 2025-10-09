package com.example.Quiz.Hub.service.Auth;

import com.example.Quiz.Hub.model.User;
import com.example.Quiz.Hub.payload.request.Auth.LoginRequest;
import com.example.Quiz.Hub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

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
