package ru.vitiacat.alakufar.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.vitiacat.alakufar.dto.CreateItemDto;
import ru.vitiacat.alakufar.dto.ItemResponse;
import ru.vitiacat.alakufar.entities.User;
import ru.vitiacat.alakufar.services.ItemService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
class ItemsController {

    private final ItemService itemService;

    @PutMapping
    @PreAuthorize("isAuthenticated()")
    public ItemResponse create(@RequestBody @Valid CreateItemDto body, @AuthenticationPrincipal User user) {
        return ItemResponse.from(itemService.createItem(body, user));
    }

    @GetMapping
    public List<ItemResponse> getAll() {
        return itemService.getItems().stream().map(ItemResponse::fromWithAuthor).toList();
    }

    @GetMapping("/{id}")
    public ItemResponse getById(@PathVariable UUID id) {
        return ItemResponse.fromWithAuthor(itemService.getItem(id));
    }
}
