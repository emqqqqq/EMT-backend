package com.example.library.service;

import com.example.library.dto.CountryDTO;
import com.example.library.model.Country;
import com.example.library.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    public Optional<Country> getCountryById(Long id) {
        return countryRepository.findById(id);
    }

    public Country addCountry(CountryDTO dto) {
        Country country = new Country();
        country.setName(dto.getName());
        country.setContinent(dto.getContinent());

        return countryRepository.save(country);
    }

    public Optional<Country> updateCountry(Long id, CountryDTO countryData) {
        return countryRepository.findById(id).map(country -> {
            country.setName(countryData.getName());
            country.setContinent(countryData.getContinent());
            return countryRepository.save(country);
        });
    }

    public boolean deleteCountry(Long id) {
        if (countryRepository.existsById(id)) {
            countryRepository.deleteById(id);
            return true;
        }
        return false;
    }
}