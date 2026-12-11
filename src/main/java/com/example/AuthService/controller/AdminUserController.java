//package com.example.AuthService.controller;
//
//
//
//import com.example.AuthService.DTO.CreateUserByAdminRequestDto;
//import com.example.AuthService.DTO.UserResponseDto;
//import com.example.AuthService.Service.AuthService;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/admin/users")
//@RequiredArgsConstructor
//public class AdminUserController {
//
//    private final AuthService authService;
//
//    @PostMapping
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<UserResponseDto> createUser(
//            @Valid @RequestBody CreateUserByAdminRequestDto dto) {
//        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signupByAdmin(dto));
//    }
//}
