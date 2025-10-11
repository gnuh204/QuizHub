package com.example.Quiz.Hub.validatior;

import com.example.Quiz.Hub.payload.request.Auth.RegisterRequest;

public class PasswordMatchesValidator implements jakarta.validation.ConstraintValidator<PasswordMatches, RegisterRequest> {
 @Override
 public boolean isValid(RegisterRequest registerRequest, jakarta.validation.ConstraintValidatorContext context) {
     if (registerRequest == null || registerRequest.getPassword() == null || registerRequest.getConfirmPassword() == null) {
        return false;
     }
     boolean matches = registerRequest.getPassword().equals(registerRequest.getConfirmPassword());
        if (!matches) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Passwords do not match")
                    .addPropertyNode("confirmPassword")
                    .addConstraintViolation();
        }
        return matches;
 }
    
}
