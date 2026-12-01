package com.bookstore.mvp;

import com.bookstore.mvp.entity.Book;
import com.bookstore.mvp.entity.Category;
import com.bookstore.mvp.repository.BookRepository;
import com.bookstore.mvp.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookstoreMvpApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookstoreMvpApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(CategoryRepository catRepo, BookRepository bookRepo) {
        return args -> {
            Category c1 = catRepo.save(new Category("Công nghệ thông tin"));
            Category c2 = catRepo.save(new Category("Kỹ năng & Kinh tế"));
            Category c3 = catRepo.save(new Category("Văn học"));

            bookRepo.save(new Book("Clean Code", "Robert C. Martin", 320000.0, 15, "https://placehold.co/200x280?text=Clean+Code", c1));
            bookRepo.save(new Book("Design Patterns", "Gang of Four", 450000.0, 10, "https://placehold.co/200x280?text=Design+Patterns", c1));
            bookRepo.save(new Book("Đắc Nhân Tâm", "Dale Carnegie", 95000.0, 30, "https://placehold.co/200x280?text=Dac+Nhan+Tam", c2));
            bookRepo.save(new Book("Nhà Giả Kim", "Paulo Coelho", 85000.0, 25, "https://placehold.co/200x280?text=Nha+Gia+Kim", c3));
        };
    }
}
