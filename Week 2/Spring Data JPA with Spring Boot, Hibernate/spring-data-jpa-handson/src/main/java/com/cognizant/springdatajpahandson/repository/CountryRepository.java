package com.cognizant.springdatajpahandson.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cognizant.springdatajpahandson.model.Country;

@Repository
public interface CountryRepository extends JpaRepository<Country, String> {

}