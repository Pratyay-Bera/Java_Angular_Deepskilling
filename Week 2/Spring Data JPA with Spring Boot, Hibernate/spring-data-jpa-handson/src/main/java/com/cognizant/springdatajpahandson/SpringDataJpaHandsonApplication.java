package com.cognizant.springdatajpahandson;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.cognizant.springdatajpahandson.service.CountryService;

@SpringBootApplication
public class SpringDataJpaHandsonApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataJpaHandsonApplication.class, args);
    }

    @Bean
    CommandLineRunner run(CountryService countryService) {
        return args -> {
            System.out.println("Countries in Database:");
            countryService.getAllCountries().forEach(System.out::println);
        };
    }
}