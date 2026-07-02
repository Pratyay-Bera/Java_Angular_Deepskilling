package com.example.restdemo.service;

import com.example.restdemo.model.Country;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService {

    private final List<Country> countries = List.of(
            new Country("IN", "India", 1_428_600_000L),
            new Country("US", "United States", 341_800_000L),
            new Country("JP", "Japan", 123_300_000L),
            new Country("DE", "Germany", 84_500_000L)
    );

    public List<Country> getAllCountries() {
        return countries;
    }

    public Optional<Country> getByCode(String code) {
        return countries.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst();
    }
}
