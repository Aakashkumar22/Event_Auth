package com.example.AuthService;



import com.example.AuthService.DTO.AuthRequestDto;
import com.example.AuthService.DTO.SignupRequestDto;
import com.example.AuthService.DTO.UserResponseDto;
import com.example.AuthService.Service.AuthService;
import com.example.AuthService.Service.JwtService;

import com.example.AuthService.controller.AuthController;
import jakarta.servlet.http.Cookie;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = AuthController.class,
        properties = "cookie.expiry=3600"
)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

    @MockBean
    private AuthenticationManager authenticationManager;

    @MockBean
    private JwtService jwtService;

    private String accessToken = "mockJwtToken";

    @BeforeEach
    void setUp() {
        when(jwtService.generateToken("test@example.com", "USER"))
                .thenReturn(accessToken);
    }

    // TEST 1: Successful Signup

    @Test
    void signup_Success() throws Exception {

        String request = """
            {
                "name": "Test User",
                "email": "test@example.com",
                "password": "Test@12345",
                "phoneNumber": "9876543210"
            }
            """;

        mockMvc.perform(post("/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isCreated());

        verify(authService, times(1))
                .signupPublic(any(SignupRequestDto.class));
    }

    // TEST 2: Invalid Signup Request

    @Test
    void signup_InvalidRequest_ShouldReturnBadRequest()
            throws Exception {

        String request = """
            {
                "name": "",
                "email": "invalid-email",
                "password": ""
            }
            """;

        mockMvc.perform(post("/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isBadRequest());

        verify(authService, never())
                .signupPublic(any(SignupRequestDto.class));
    }

    // TEST 3: Successful Signin

    @Test
    void signin_Success() throws Exception {

        String request = """
            {
                "email": "test@example.com",
                "password": "Test@12345"
            }
            """;

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "test@example.com",
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_USER"))
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        mockMvc.perform(post("/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.role").value("USER"))
                .andExpect(jsonPath("$.token").value(accessToken))
                .andExpect(header().exists("Set-Cookie"));

        verify(authenticationManager, times(1))
                .authenticate(any());

        verify(jwtService, times(1))
                .generateToken("test@example.com", "USER");
    }

    // TEST 4: Successful ADMIN Signin

    @Test
    void signin_AdminSuccess() throws Exception {

        String request = """
            {
                "email": "admin@example.com",
                "password": "Admin@12345"
            }
            """;

        var authentication =
                UsernamePasswordAuthenticationToken.authenticated(
                        "admin@example.com",
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        when(jwtService.generateToken("admin@example.com", "ADMIN"))
                .thenReturn("adminJwtToken");

        mockMvc.perform(post("/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.role").value("ADMIN"))
                .andExpect(jsonPath("$.token").value("adminJwtToken"));

        verify(jwtService)
                .generateToken("admin@example.com", "ADMIN");
    }

    // TEST 5: Invalid Signin Request

    @Test
    void signin_InvalidRequest_ShouldReturnBadRequest()
            throws Exception {

        String request = """
            {
                "email": "invalid-email",
                "password": ""
            }
            """;

        mockMvc.perform(post("/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isBadRequest());

        verify(authenticationManager, never())
                .authenticate(any());
    }

    // TEST 6: Incorrect Credentials

    @Test
    void signin_InvalidCredentials_ShouldFail()
            throws Exception {

        String request = """
            {
                "email": "test@example.com",
                "password": "WrongPassword"
            }
            """;

        when(authenticationManager.authenticate(any()))
                .thenThrow(new org.springframework.security.authentication
                        .BadCredentialsException("Invalid credentials"));

        mockMvc.perform(post("/auth/signin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))

                .andExpect(status().isUnauthorized());

        verify(jwtService, never())
                .generateToken(any(), any());
    }
}

