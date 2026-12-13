package com.example.AuthService.DTO;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddSeatsRequestDto {
    @NotNull
    @Min(1)
    private Integer seats;
}
