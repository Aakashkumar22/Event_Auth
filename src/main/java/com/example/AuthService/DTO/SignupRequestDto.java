//package com.example.AuthService.DTO;
//
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.*;
//
//@Getter @Setter @Builder
//@NoArgsConstructor @AllArgsConstructor
//public class SignupRequestDto {
//
//    @NotBlank
//    private String name;
//
//    @Email @NotBlank
//    private String email;
//
//    @NotBlank @Size(min = 6)
//    private String password;
//
//    private String phoneNumber;
//
//    // NO role field — public signup can never escalate
//}
