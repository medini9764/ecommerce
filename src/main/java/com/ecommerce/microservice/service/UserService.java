package com.ecommerce.microservice.service;

import com.ecommerce.microservice.dto.RegisterRequest;
import com.ecommerce.microservice.model.User;
import com.ecommerce.microservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // 🔴 In production: encode password!
        user.setEmail(request.getEmail());

        return userRepository.save(user);
    }
}
