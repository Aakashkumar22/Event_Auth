//package com.example.AuthService.controller;
//
//
//import com.example.AuthService.DTO.AuthRequestDto;
//import com.example.AuthService.DTO.SignupRequestDto;
//import com.example.AuthService.DTO.UserResponseDto;
//import com.example.AuthService.Service.AuthService;
//import com.example.AuthService.Service.JwtService;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.security.authentication.*;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@RestController
//@RequestMapping("/auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final AuthService authService;
//    private final AuthenticationManager authenticationManager;
//    private final JwtService jwtService;
//
//    @Value("${cookie.expiry}") private int cookieExpiry;
//
//    @PostMapping("/signup")
//    public ResponseEntity<UserResponseDto> signup(@Valid @RequestBody SignupRequestDto dto) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupPublic(dto));
//    }
//
//    @PostMapping("/signin")
//    public ResponseEntity<?> signin(@Valid @RequestBody AuthRequestDto dto,
//                                    HttpServletResponse response) {
//        Authentication auth = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
//
//        String role = auth.getAuthorities().stream()
//                .findFirst()
//                .map(a -> a.getAuthority().replace("ROLE_", ""))
//                .orElse("USER");
//
//        String token = jwtService.generateToken(dto.getEmail(), role);
//
//        ResponseCookie cookie = ResponseCookie.from("jwtToken", token)
//                .httpOnly(true).secure(false).sameSite("Lax")
//                .path("/").maxAge(cookieExpiry).build();
//        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//
//        return ResponseEntity.ok(Map.of("success", true, "role", role, "token", token));
//    }
//}
