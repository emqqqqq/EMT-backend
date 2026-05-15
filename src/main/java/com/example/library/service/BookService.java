package com.example.library.service;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BookListDTO;
import com.example.library.events.BookRentedEvent;
import com.example.library.events.BookUnavailableEvent;
import com.example.library.listeners.BookHistoryListener;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.model.Category;
import com.example.library.model.State;
import com.example.library.projections.BookDetailsProjection;
import com.example.library.projections.BookShortProjection;
import com.example.library.projections.BookStatsProjection;
import com.example.library.projections.BookSummaryProjection;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ApplicationEventPublisher publisher;
    private final BookHistoryListener historyListener;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, ApplicationEventPublisher publisher, BookHistoryListener historyListener) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisher = publisher;
        this.historyListener = historyListener;
    }

    public List<Book> filterByCategory(Category category) {
        return bookRepository.findByCategoryAndDeletedFalse(category);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findByDeletedFalse();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findByIdAndDeletedFalse(id);
    }

    public Book addBook(BookDTO dto) {
        Author author = authorRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Book book = new Book();
        book.setName(dto.getName());
        book.setCategory(dto.getCategory());
        book.setAuthor(author);
        book.setAvailableCopies(dto.getAvailableCopies());
        book.setState(State.GOOD);
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());

        Book saved = bookRepository.save(book);
        historyListener.handleBookAdded(saved.getId());
        return saved;
    }

    public Optional<Book> updateBook(Long id, BookDTO dto) {
        return bookRepository.findById(id).map(book -> {
            Author author = authorRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new RuntimeException("Author not found"));

            book.setName(dto.getName());
            book.setCategory(dto.getCategory());
            book.setAuthor(author);
            book.setAvailableCopies(dto.getAvailableCopies());
            book.setUpdatedAt(LocalDateTime.now());

            Book saved = bookRepository.save(book);

            historyListener.handleBookUpdated(saved.getId());

            return saved;
        });
    }

    public boolean deleteBook(Long id) {
        return bookRepository.findByIdAndDeletedFalse(id).map(book -> {
            book.setDeleted(true);
            book.setUpdatedAt(LocalDateTime.now());
            Book saved = bookRepository.save(book);

            historyListener.handleBookDeleted(saved.getId());

            return true;
        }).orElse(false);
    }

    //rentanje na kniga so eventi
    public Optional<Book> rentBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No available copies");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        if (book.getAvailableCopies() == 0) {
            book.setState(State.BAD);
            publisher.publishEvent(new BookUnavailableEvent(this, book));
        }

        book.setUpdatedAt(LocalDateTime.now());
        Book saved = bookRepository.save(book);

        publisher.publishEvent(new BookRentedEvent(this, book));

//        historyListener.handleBookRented(saved.getId());

        return Optional.of(book);
    }

    //filtriranje, sort i page na bookdto
    public Page<BookListDTO> findFiltered(
            Category category,
            State state,
            Long authorId,
            Boolean available,
            Pageable pageable
    ) {
        return bookRepository.findFiltered(category, state, authorId, available, pageable)
                .map(book -> new BookListDTO(
                        book.getId(),
                        book.getName(),
                        book.getCategory(),
                        book.getState(),
                        book.getAvailableCopies()
                ));
    }

    //proekcija so kratok opis
    public Page<BookShortProjection> getBooksShort(Pageable pageable) {
        return bookRepository.findAllBy(pageable);
    }

    //proekcija so detalen opis
    public Page<BookDetailsProjection> getBooksDetailed(Pageable pageable) {
        return bookRepository.findAllDetailed(pageable);
    }

    //entity graph vcituvanje na avtor i drzava so sekoja kniga
    public List<Book> findAllWithAuthorAndCountry() {
        return bookRepository.findAllWithAuthorAndCountry();
    }

    //summary na knigite preku view
    public List<BookSummaryProjection> getAllBooksSummary() {
        return bookRepository.findAllBooksSummary();
    }

    //stats na knigite preku materialized view(skladiran)
    public List<BookStatsProjection> getBookStats() {
        return bookRepository.findAllStats();
    }
}