//package com.example.AuthService;
//
//
//import com.example.AuthService.DTO.SignupRequestDto;
//import com.example.AuthService.Service.AuthService;
//import com.example.AuthService.Service.JwtService;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class AuthControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private AuthService authService;
//
//    @MockBean
//    private JwtService jwtService;
//
//    @MockBean
//    private AuthenticationManager authenticationManager;
//
//    @Test
//    void register_ShouldReturnBadRequest_WhenInvalidData() throws Exception {
//        // Invalid email and too short password
//        SignupRequestDto invalidDto = SignupRequestDto.builder()
//                .name("Test")
//                .email("invalid-email") // Fails @Email validation
//                .password("123")        // Fails @Size(min = 6) validation
//                .build();
//
//        mockMvc.perform(post("/api/auth/register")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(invalidDto)))
//                .andExpect(status().isBadRequest());
//    }
//}
