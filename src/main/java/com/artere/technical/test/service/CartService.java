package com.artere.technical.test.service;

import com.artere.technical.test.model.Cart;
import com.artere.technical.test.model.Item;
import com.artere.technical.test.model.Product;
import com.artere.technical.test.repository.CartRepository;
import com.artere.technical.test.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    private Cart createNewCart(Cart cart) {
        return cartRepository.save(cart);
    }

    public Cart addItemToCart(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        Optional<Item> itemToUpdate = cart.getItems().stream().filter(item -> productId.equals(item.getProduct().getId())).findFirst();

        if (itemToUpdate.isPresent()) {
            itemToUpdate.get().setQuantity(itemToUpdate.get().getQuantity() + quantity);
        } else {
            Item newItem = new Item();
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setCart(cart);
            cart.getItems().add(newItem);
        }

        return cartRepository.save(cart);
    }

    public Cart updateQuantity(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        Product product = productRepository.findById(productId).orElseThrow();

        cart.getItems().forEach(item -> {
            if(productId.equals(item.getProduct().getId())) {
                item.setQuantity(quantity);
            }
        });

        return cartRepository.save(cart);
    }

    public Cart RemoveProductFromCart(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        cart.getItems().removeIf(item -> productId.equals(item.getProduct()));
        return cartRepository.save(cart);
    }

    public BigDecimal calculateTotalPrice(Long cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow();
        return cart.getItems().stream()
                .map(item -> item.getProduct().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }



}
