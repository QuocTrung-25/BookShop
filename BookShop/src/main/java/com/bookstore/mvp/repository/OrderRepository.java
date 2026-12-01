package com.bookstore.mvp.repository;

import com.bookstore.mvp.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
