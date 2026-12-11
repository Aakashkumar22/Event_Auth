//package com.example.AuthService.Service;
//
//
//
//import com.example.AuthService.DTO.CreateUserByAdminRequestDto;
//import com.example.AuthService.DTO.SignupRequestDto;
//import com.example.AuthService.DTO.UserResponseDto;
//import com.example.AuthService.Model.Role;
//import com.example.AuthService.Model.User;
//import com.example.AuthService.Repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    /** Public signup — ALWAYS USER. */
//    @Transactional
//    public UserResponseDto signupPublic(SignupRequestDto dto) {
//        return createUser(dto.getName(), dto.getEmail(), dto.getPassword(),
//                dto.getPhoneNumber(), Role.USER);
//    }
//
//    /** Admin-only — role supplied by the caller (already validated by @PreAuthorize). */
//    @Transactional
//    public UserResponseDto signupByAdmin(CreateUserByAdminRequestDto dto) {
//        return createUser(dto.getName(), dto.getEmail(), dto.getPassword(),
//                dto.getPhoneNumber(), dto.getRole());
//    }
//
//    private UserResponseDto createUser(String name, String email, String rawPassword,
//                                       String phoneNumber, Role role) {
//        if (userRepository.existsByEmail(email)) {
//            throw new IllegalArgumentException("Email already registered: " + email);
//        }
//
//        User user = User.builder()
//                .name(name)
//                .email(email)
//                .password(passwordEncoder.encode(rawPassword))
//                .phoneNumber(phoneNumber)
//                .role(role)
//                .build();
//
//        User saved = userRepository.save(user);
//
//        return UserResponseDto.builder()
//                .id(saved.getId())
//                .name(saved.getName())
//                .email(saved.getEmail())
//                .phoneNumber(saved.getPhoneNumber())
//                .role(saved.getRole().name())
//                .build();
//    }
//}
