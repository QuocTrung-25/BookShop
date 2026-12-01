package com.bookstore.mvp.service;

import com.bookstore.mvp.entity.Book;
import com.bookstore.mvp.entity.Category;
import com.bookstore.mvp.repository.BookRepository;
import com.bookstore.mvp.repository.CategoryRepository;
import com.bookstore.mvp.repository.OrderItemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final OrderItemRepository orderItemRepository;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository,
                       OrderItemRepository orderItemRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public List<Book> getAllBooks(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword);
        }
        return bookRepository.findAll();
    }

    public Book saveBook(Book book) {
        book.setCategory(resolveCategory(book));
        validateBook(book);
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy sách."));
        book.setCategory(resolveCategory(book));
        validateBook(book);
        existing.setTitle(book.getTitle().trim());
        existing.setAuthor(book.getAuthor().trim());
        existing.setPrice(book.getPrice());
        existing.setStock(book.getStock());
        existing.setImageUrl(book.getImageUrl());
        existing.setCategory(book.getCategory());
        return bookRepository.save(existing);
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy sách.");
        }
        if (orderItemRepository.existsByBook_Id(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Không thể xóa sách đã có trong đơn hàng.");
        }
        bookRepository.deleteById(id);
    }

    private Category resolveCategory(Book book) {
        if (book.getCategory() == null || book.getCategory().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vui lòng chọn thể loại sách.");
        }
        return categoryRepository.findById(book.getCategory().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Thể loại không hợp lệ."));
    }

    private void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()
                || book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tên sách và tác giả không được để trống.");
        }
        if (book.getPrice() == null || book.getPrice() < 0
                || book.getStock() == null || book.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Giá và tồn kho phải là số không âm.");
        }
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());
    }
}
