//package com.example.AuthService.DTO;
//
//
//
//import com.example.AuthService.Model.Role;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Size;
//import lombok.*;
//
//@Getter @Setter @Builder
//@NoArgsConstructor @AllArgsConstructor
//public class CreateUserByAdminRequestDto {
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
//    @NotNull
//    private
//    Role role;   // ADMIN or USER — admin decides
//}