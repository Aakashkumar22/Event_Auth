//package com.example.AuthService;
//
//
//import com.example.AuthService.DTO.SignupRequestDto;
//import com.example.AuthService.DTO.UserResponseDto;
//import com.example.AuthService.Model.Role;
//import com.example.AuthService.Model.User;
//import com.example.AuthService.Repository.UserRepository;
//import com.example.AuthService.Service.AuthService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//public class AuthServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Mock
//    private PasswordEncoder passwordEncoder;
//
//    @InjectMocks
//    private AuthService authService;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void signupPublic_ShouldThrowException_WhenEmailExists() {
//        SignupRequestDto dto = new SignupRequestDto();
//        dto.setEmail("test@test.com");
//
//        when(userRepository.existsByEmail("test@test.com")).thenReturn(true);
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            authService.signupPublic(dto);
//        });
//        assertEquals("Email already registered: test@test.com", exception.getMessage());
//    }
//
//    @Test
//    void signupPublic_ShouldSaveUser_WhenValid() {
//        SignupRequestDto dto = new SignupRequestDto();
//        dto.setName("John");
//        dto.setEmail("john@test.com");
//        dto.setPassword("password123");
//        dto.setPhoneNumber("1234567890");
//
//        when(userRepository.existsByEmail("john@test.com")).thenReturn(false);
//        when(passwordEncoder.encode("password123")).thenReturn("hashed_password");
//
//        User savedUser = User.builder()
//                .id(1L)
//                .name("John")
//                .email("john@test.com")
//                .password("hashed_password")
//                .phoneNumber("1234567890")
//                .role(Role.USER)
//                .build();
//
//        when(userRepository.save(any(User.class))).thenReturn(savedUser);
//
//        UserResponseDto response = authService.signupPublic(dto);
//
//        assertNotNull(response);
//        assertEquals("john@test.com", response.getEmail());
//        assertEquals("USER", response.getRole());
//        verify(userRepository, times(1)).save(any(User.class));
//    }
//}
