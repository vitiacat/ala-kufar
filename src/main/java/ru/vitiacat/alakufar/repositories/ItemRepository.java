package ru.vitiacat.alakufar.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.vitiacat.alakufar.entities.Item;

import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
    @Query("SELECT i FROM Item i WHERE " +
            "(:cityId IS NULL OR i.city.id = :cityId) AND " +
            "(:query IS NULL OR LOWER(i.title) LIKE :query)")
    Page<Item> search(
            @Param("query") String query,
            @Param("cityId") Integer cityId,
            Pageable pageable
    );
}
