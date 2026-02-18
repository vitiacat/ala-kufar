package ru.vitiacat.alakufar.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import ru.vitiacat.alakufar.dto.CreateItemDto;
import ru.vitiacat.alakufar.entities.Item;
import ru.vitiacat.alakufar.entities.User;
import ru.vitiacat.alakufar.repositories.CityRepository;
import ru.vitiacat.alakufar.repositories.ItemRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ItemsService {
    private final ItemRepository itemRepository;
    private final CityRepository cityRepository;

    public Page<Item> getItems(int page) {
        Pageable pageable = PageRequest.of(
                page,
                20,
                Sort.by("createdAt").descending().and(Sort.by("title").ascending())
        );
        return itemRepository.findAll(pageable);
    }

    public Page<Item> getItemsByCity(int cityId, int page) {
        Pageable pageable = PageRequest.of(
                page,
                20,
                Sort.by("createdAt").descending().and(Sort.by("title").ascending())
        );
        return itemRepository.findAllByCity_Id(cityId, pageable);
    }

    public Item getItem(UUID id) {
        return itemRepository.findById(id).orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    public Item createItem(CreateItemDto data, User user) {
        var city = cityRepository.findById(data.getCityId())
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND, "City not found"));

        var listing = new Item();
        listing.setTitle(data.getTitle());
        listing.setDescription(data.getDescription());
        listing.setPrice(data.getPrice());
        listing.setAuthor(user);
        listing.setCity(city);
        itemRepository.saveAndFlush(listing);
        return listing;
    }
}
