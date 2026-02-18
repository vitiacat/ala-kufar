package ru.vitiacat.alakufar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import ru.vitiacat.alakufar.entities.User;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class UserResponse {
    private UUID id;
    private String name;
    private String city;
    private @Nullable List<ItemResponse> items;

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getCity(), null);
    }

    public static UserResponse fromWithItems(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getCity(),
                user.getItems().stream().map(ItemResponse::from).toList()
        );
    }
}
