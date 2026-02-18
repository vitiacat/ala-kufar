package ru.vitiacat.alakufar.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vitiacat.alakufar.entities.City;

public interface CityRepository extends JpaRepository<City, Integer> {
}
