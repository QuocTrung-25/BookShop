package com.bookstore.mvp.repository;

import com.bookstore.mvp.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
