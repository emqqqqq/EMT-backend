package com.example.library.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class WishListItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Book book;
}
