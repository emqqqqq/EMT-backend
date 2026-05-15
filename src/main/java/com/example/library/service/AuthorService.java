package com.example.library.service;

import com.example.library.dto.AuthorDTO;
import com.example.library.model.Author;
import com.example.library.model.Country;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final CountryRepository countryRepository;

    public AuthorService(AuthorRepository authorRepository, CountryRepository countryRepository) {
        this.authorRepository = authorRepository;
        this.countryRepository = countryRepository;
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    public Author addAuthor(AuthorDTO dto) {
        Country country = countryRepository.findById(dto.getCountryId())
                .orElseThrow(() -> new RuntimeException("Country not found"));

        Author author = new Author();
        author.setName(dto.getName());
        author.setSurname(dto.getSurname());
        author.setCountry(country);
        return authorRepository.save(author);
    }

    public Optional<Author> updateAuthor(Long id, AuthorDTO authorData) {
        return authorRepository.findById(id).map(author -> {
            author.setName(authorData.getName());
            author.setSurname(authorData.getSurname());
            author.setUpdatedAt(LocalDateTime.now());
            Country country = countryRepository.findById(authorData.getCountryId())
                    .orElseThrow(() -> new RuntimeException("Country not found"));
            author.setCountry(country);
            return authorRepository.save(author);
        });
    }

    public boolean deleteAuthor(Long id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}