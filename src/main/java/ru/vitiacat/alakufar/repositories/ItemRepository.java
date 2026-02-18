package ru.vitiacat.alakufar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vitiacat.alakufar.entities.Item;

import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
}
