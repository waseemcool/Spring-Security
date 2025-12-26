package com.kss.learn.springsecurity.service;

import com.kss.learn.springsecurity.entity.User;
import com.kss.learn.springsecurity.enums.Role;
import com.kss.learn.springsecurity.repository.UserDetailsRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UserDetailsRepo userDetailsRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            if(userDetailsRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                //admin.setRole("ROLE_ADMIN");
                admin.setRole(Role.ADMIN);

                userDetailsRepo.save(admin);
                System.out.println("Default Admin Created");
            }

            if(userDetailsRepo.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setRole(Role.USER);

                userDetailsRepo.save(user);
                System.out.println("Default User Created");
            }
        };
    }

}