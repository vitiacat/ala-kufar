package ru.vitiacat.alakufar.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.vitiacat.alakufar.dto.CreateItemDto;
import ru.vitiacat.alakufar.dto.ItemResponse;
import ru.vitiacat.alakufar.dto.PagedItemResponse;
import ru.vitiacat.alakufar.entities.Item;
import ru.vitiacat.alakufar.entities.User;
import ru.vitiacat.alakufar.services.ItemsService;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
class ItemsController {

    private final ItemsService itemsService;

    @PutMapping
    @PreAuthorize("isAuthenticated()")
    public ItemResponse create(@RequestBody @Valid CreateItemDto body, @AuthenticationPrincipal User user) {
        return ItemResponse.from(itemsService.createItem(body, user));
    }

    @GetMapping
    public PagedItemResponse getAll(@RequestParam(required = false, defaultValue = "0") int page,
                                    @RequestParam(required = false) Optional<Integer> city) {
        Page<Item> items;

        if (city.isPresent()) {
            items = itemsService.getItemsByCity(city.get(), page);
        } else {
            items = itemsService.getItems(page);
        }

        return PagedItemResponse.fromWithAuthor(items);
    }

    @GetMapping("/{id}")
    public ItemResponse getById(@PathVariable UUID id) {
        return ItemResponse.fromWithAuthor(itemsService.getItem(id));
    }
}
