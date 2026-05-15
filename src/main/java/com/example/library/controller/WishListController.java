package com.example.library.controller;

import com.example.library.dto.WishListDTO;
import com.example.library.model.WishListItem;
import com.example.library.service.WishListService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishListController {

    private final WishListService service;

    public WishListController(WishListService service) {
        this.service = service;
    }

    @GetMapping
    public List<WishListItem> getWishlist(@AuthenticationPrincipal UserDetails user) {
        return service.getWishlist(user);
    }

    @PostMapping
    public Long add(@RequestBody WishListDTO dto,
                    @AuthenticationPrincipal UserDetails user) {

        WishListItem item = service.addToWishlist(dto, user);
        return item.getId();
    }

    @DeleteMapping("/{bookId}")
    public void remove(@PathVariable Long bookId,
                       @AuthenticationPrincipal UserDetails user) {
        service.removeFromWishlist(user, bookId);
    }
}