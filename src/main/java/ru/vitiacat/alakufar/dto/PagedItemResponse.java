package ru.vitiacat.alakufar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.domain.Page;
import ru.vitiacat.alakufar.entities.Item;

import java.util.List;

@Data
@AllArgsConstructor
public class PagedItemResponse {
    private int pages;
    private List<ItemResponse> items;

    public static PagedItemResponse fromWithAuthor(Page<Item> item) {
        return new PagedItemResponse(item.getTotalPages(), item.getContent().stream().map(ItemResponse::fromWithAuthor).toList());
    }
}
