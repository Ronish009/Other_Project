package com.javatechie.respository;

import com.javatechie.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByProductId(String productId);
    void deleteByProductId(String productId);
}
