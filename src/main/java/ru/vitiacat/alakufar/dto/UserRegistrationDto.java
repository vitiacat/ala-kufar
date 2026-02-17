package ru.vitiacat.alakufar.dto;

import lombok.Data;

@Data
public class UserRegistrationDto {
    private String email;
    private String password;

    private String name;
    private String city;
}
