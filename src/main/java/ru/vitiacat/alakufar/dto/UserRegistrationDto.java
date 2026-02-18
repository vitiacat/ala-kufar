package ru.vitiacat.alakufar.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegistrationDto {
    @Email
    @NotBlank
    private String email;
    @Size(min = 8, max = 64)
    @NotBlank
    private String password;

    @NotBlank
    @Size(min = 2, max = 12)
    private String name;
    @NotBlank
    private String city;
}
