package ru.vitiacat.alakufar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import ru.vitiacat.alakufar.entities.City;

@Data
@AllArgsConstructor
public class CityResponse {
    private int id;
    private String name;

    public static CityResponse from(City city) {
        return new CityResponse(city.getId(), city.getName());
    }
}
