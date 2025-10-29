package com.ecommerce.microservice;

import com.ecommerce.microservice.model.User;
import com.ecommerce.microservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) { // insert only if table is empty
            User user = new User();
            user.setUsername("admin");
            user.setPassword("password"); // For production, use BCrypt encoder!
            userRepository.save(user);
            System.out.println("✅ Admin user created");
        }
    }
}
