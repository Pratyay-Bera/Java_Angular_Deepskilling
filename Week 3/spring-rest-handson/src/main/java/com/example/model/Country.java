package com.example.model;

public class Country {

    private String code;
    private String name;
    private long population;

    // Required for Spring XML config to instantiate + set properties
    public Country() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    @Override
    public String toString() {
        return "Country{code='" + code + "', name='" + name + "', population=" + population + "}";
    }
}