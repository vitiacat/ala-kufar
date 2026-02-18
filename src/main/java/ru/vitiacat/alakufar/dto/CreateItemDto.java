package ru.vitiacat.alakufar.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateItemDto {
    @Size(min = 8, max = 32)
    @NotBlank
    private String title;

    @Size(min = 8, max = 256)
    @NotBlank
    private String description;

    @NotNull
    private Integer cityId;

    @DecimalMax("9999999.0")
    @NotNull
    private Double price;
}
