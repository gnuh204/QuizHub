package com.example.Quiz.Hub.service.Auth;

import java.sql.Timestamp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Quiz.Hub.common.OtpStatus;
import com.example.Quiz.Hub.model.VerificationCode;
import com.example.Quiz.Hub.repository.VerificationRepository;



import com.example.Quiz.Hub.repository.UserRepository; // IMPORT MỚI

@Service
public class OtpService {
    private static Logger logger = LoggerFactory.getLogger(OtpService.class);
    @Autowired
    private VerificationRepository verificationRepository;
    @Autowired
    private EmailService emailService;
    @Autowired 
    private UserRepository userRepository; 
     @Transactional 
    public void generateAndSendOtp(String email, String name) {
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);
        Timestamp now = new Timestamp(System.currentTimeMillis());
        Timestamp expiresAt = new Timestamp(now.getTime() + 5 * 60 * 1000); 
        VerificationCode verificationCode = verificationRepository.findByEmail(email)
                .orElse(new VerificationCode());
        verificationCode.setEmail(email);
        verificationCode.setCode(otp);
        verificationCode.setCreatedAt(now);
        verificationCode.setExpiresAt(expiresAt);
        verificationRepository.save(verificationCode);
        emailService.sendVerificationEmail(email, name, otp);
    
    
}
     @Transactional 
    public OtpStatus verifyOtp(String email, String code) {
        String normalizedEmail = email.trim().toLowerCase();
        String normalizedCode = code.trim();
        return verificationRepository.findByEmailAndCode(normalizedEmail, normalizedCode)
                .map(verificationCode -> {
                    if (verificationCode.getExpiresAt().toInstant().isBefore(java.time.Instant.now())) {
                        logger.info("OTP expired for email: {}", normalizedEmail);
                        verificationRepository.deleteByEmail(normalizedEmail);
                        return OtpStatus.EXPIRED;
                    } else {
                        userRepository.findByEmail(normalizedEmail).ifPresent(user -> {
                            user.setIsverified(true);
                            userRepository.save(user);
                            logger.info("User {} is now verified.", normalizedEmail);
                        });
                        
                        verificationRepository.deleteByEmail(normalizedEmail);
                        logger.info("OTP verified for email: {}", normalizedEmail);
                        return OtpStatus.VERIFIED;
                    }
                })
                .orElseGet(() -> {
                    logger.info("Invalid OTP attempt for email: {}", normalizedEmail);
                    return OtpStatus.INVALID;
                });

    }
}