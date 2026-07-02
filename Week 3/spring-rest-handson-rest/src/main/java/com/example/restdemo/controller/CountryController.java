package com.example.restdemo.controller;

import com.example.restdemo.model.Country;
import com.example.restdemo.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryService countryService;

    // Constructor injection (recommended over field injection)
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    // REST - Country Web Service: return list of all countries
    @GetMapping
    public List<Country> getAllCountries() {
        return countryService.getAllCountries();
    }

    // REST - Get country based on country code
    @GetMapping("/{code}")
    public ResponseEntity<Country> getCountryByCode(@PathVariable String code) {
        return countryService.getByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}