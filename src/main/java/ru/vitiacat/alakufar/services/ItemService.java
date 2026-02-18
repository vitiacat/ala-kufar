package ru.vitiacat.alakufar.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import ru.vitiacat.alakufar.dto.CreateItemDto;
import ru.vitiacat.alakufar.entities.Item;
import ru.vitiacat.alakufar.entities.User;
import ru.vitiacat.alakufar.repositories.ItemRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final ItemRepository itemRepository;

    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    public Item getItem(UUID id) {
        return itemRepository.findById(id).orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    public Item createItem(CreateItemDto data, User user) {
        System.out.println(data.toString());
        var listing = new Item();
        listing.setTitle(data.getTitle());
        listing.setDescription(data.getDescription());
        listing.setPrice(data.getPrice());
        listing.setAuthor(user);
        itemRepository.saveAndFlush(listing);
        return listing;
    }
}
