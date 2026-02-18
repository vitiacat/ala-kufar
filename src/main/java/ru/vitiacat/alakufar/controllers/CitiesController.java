package ru.vitiacat.alakufar.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.vitiacat.alakufar.dto.CityResponse;
import ru.vitiacat.alakufar.services.CitiesService;

import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
class CitiesController {
    private final CitiesService citiesService;

    @GetMapping
    public List<CityResponse> getCities() {
        return citiesService.getCities().stream().map(CityResponse::from).toList();
    }
}
