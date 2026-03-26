package com.artere.technical.test.repository;

import com.artere.technical.test.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
