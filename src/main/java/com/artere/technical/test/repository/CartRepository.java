package com.artere.technical.test.repository;

import com.artere.technical.test.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
