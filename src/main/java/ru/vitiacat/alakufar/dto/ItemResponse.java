package ru.vitiacat.alakufar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import ru.vitiacat.alakufar.entities.Item;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ItemResponse {
    private UUID id;
    private String title;
    private String description;
    private double price;
    private CityResponse city;
    private LocalDateTime createdAt;
    private @Nullable UserResponse author;

    public static ItemResponse fromWithAuthor(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getTitle(),
                item.getDescription(),
                item.getPrice(),
                CityResponse.from(item.getCity()),
                item.getCreatedAt(),
                UserResponse.from(item.getAuthor())
        );
    }

    public static ItemResponse from(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getTitle(),
                item.getDescription(),
                item.getPrice(),
                CityResponse.from(item.getCity()),
                item.getCreatedAt(),
                null
        );
    }
}
