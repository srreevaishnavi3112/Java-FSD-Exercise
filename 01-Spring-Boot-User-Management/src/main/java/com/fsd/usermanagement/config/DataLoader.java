package com.fsd.usermanagement.config;

import com.fsd.usermanagement.model.User;
import com.fsd.usermanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadUsers(UserRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(user("Vaishu", "testuser@example.com", "9876543210", "ADMIN"));
                repo.save(user("Karthik", "karthik@example.com", "9123456780", "USER"));
                repo.save(user("Divya", "divya@example.com", "9988776655", "USER"));
            }
        };
    }

    private User user(String name, String email, String phone, String role) {
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPhone(phone);
        u.setRole(role);
        return u;
    }
}