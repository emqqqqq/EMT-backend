package com.example.library.service;

import com.example.library.dto.WishListDTO;
import com.example.library.model.Book;
import com.example.library.model.User;
import com.example.library.model.WishListItem;
import com.example.library.repository.BookRepository;
import com.example.library.repository.UserRepository;
import com.example.library.repository.WishListRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishListService {

    private final WishListRepository wishlistRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public WishListService(WishListRepository w, UserRepository u, BookRepository b) {
        this.wishlistRepository = w;
        this.userRepository = u;
        this.bookRepository = b;
    }

    public WishListItem addToWishlist(WishListDTO dto, UserDetails userDetails) {

        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (wishlistRepository.findByUserIdAndBookId(user.getId(), book.getId()).isPresent()) {
            throw new RuntimeException("Already in wishlist");
        }

        WishListItem item = new WishListItem();
        item.setUser(user);
        item.setBook(book);

        wishlistRepository.save(item);

        return item;
    }

    public List<WishListItem> getWishlist(UserDetails userDetails) {

        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return wishlistRepository.findByUserId(user.getId());
    }

    public void removeFromWishlist(UserDetails userDetails, Long bookId) {

        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        WishListItem item = wishlistRepository
                .findByUserIdAndBookId(user.getId(), bookId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        wishlistRepository.delete(item);
    }
}