package com.example.library.repository;

import com.example.library.model.WishListItem;
import com.example.library.model.WishListItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishListRepository extends JpaRepository<WishListItem, Long> {

    List<WishListItem> findByUserId(Long userId);

    Optional<WishListItem> findByUserIdAndBookId(Long userId, Long bookId);
}