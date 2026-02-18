package ru.vitiacat.alakufar.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.vitiacat.alakufar.entities.City;
import ru.vitiacat.alakufar.repositories.CityRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CitiesService {
    private final CityRepository cityRepository;

    public List<City> getCities() {
        return cityRepository.findAll();
    }
}
