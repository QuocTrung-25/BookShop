package com.bookstore.mvp.service;

import com.bookstore.mvp.entity.*;
import com.bookstore.mvp.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;

    public OrderService(OrderRepository orderRepository, BookRepository bookRepository) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public Order placeOrder(String customerName, String phone, String address, List<Map<String, Object>> cartItems) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setPhone(phone);
        order.setAddress(address);

        double total = 0.0;
        for (Map<String, Object> item : cartItems) {
            Long bookId = Long.valueOf(item.get("bookId").toString());
            int qty = Integer.parseInt(item.get("quantity").toString());

            Book book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sách ID: " + bookId));

            if (book.getStock() < qty) {
                throw new RuntimeException("Sách '" + book.getTitle() + "' không đủ tồn kho!");
            }

            book.setStock(book.getStock() - qty);
            bookRepository.save(book);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(book);
            orderItem.setQuantity(qty);
            orderItem.setUnitPrice(book.getPrice());

            order.getItems().add(orderItem);
            total += book.getPrice() * qty;
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
