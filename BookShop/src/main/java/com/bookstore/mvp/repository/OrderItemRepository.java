package com.bookstore.mvp.repository;

import com.bookstore.mvp.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    boolean existsByBook_Id(Long bookId);
}
