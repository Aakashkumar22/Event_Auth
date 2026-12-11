//package com.example.AuthService.Config;
//
//
//
//
//import com.example.AuthService.Model.Role;
//import com.example.AuthService.Model.User;
//import com.example.AuthService.Repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.*;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//@Configuration
//@RequiredArgsConstructor
//@Profile("dev")
//public class AdminSeederConfig {
//
//    private final com.example.AuthService.Repository.UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Value("${admin.email}")    private String adminEmail;
//    @Value("${admin.password}") private String adminPassword;
//    @Value("${admin.username:admin}") private String adminName;
//
//    @Bean
//    CommandLineRunner seedAdmin() {
//        return args -> {
//            if (userRepository.existsByEmail(adminEmail)) return;
//            userRepository.save(com.example.AuthService.Model.User.builder()
//                    .name(adminName)
//                    .email(adminEmail)
//                    .password(passwordEncoder.encode(adminPassword))
//                    .role(com.example.AuthService.Model.Role.ADMIN)
//                    .build());
//            System.out.println("Seeded admin: " + adminEmail);
//        };
//    }
//}
