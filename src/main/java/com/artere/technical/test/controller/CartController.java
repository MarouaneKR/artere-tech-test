package com.artere.technical.test.controller;

import com.artere.technical.test.model.Cart;
import com.artere.technical.test.service.CartService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@AllArgsConstructor
@RequestMapping("/carts")
public class CartController {

    private final CartService cartService;

    @PostMapping("/{cartId}/products/{productId}")
    public Cart addProduct(@PathVariable Long cartId,
                           @PathVariable Long productId,
                           @RequestParam int quantity) {
        return cartService.addItemToCart(cartId, productId, quantity);
    }

    @PutMapping("/{cartId}/products/{productId}")
    public Cart updateQuantity(@PathVariable Long cartId,
                               @PathVariable Long productId,
                               @RequestParam int quantity) {
        return cartService.updateQuantity(cartId, productId, quantity);
    }

    @DeleteMapping("/{cartId}/products/{productId}")
    public Cart removeProduct(@PathVariable Long cartId,
                              @PathVariable Long productId) {
        return cartService.RemoveProductFromCart(cartId, productId);
    }

    @GetMapping("/{cartId}/total")
    public BigDecimal total(@PathVariable Long cartId) {
        return cartService.calculateTotalPrice(cartId);
    }
}
