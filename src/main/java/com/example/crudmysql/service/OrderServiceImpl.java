package com.example.crudmysql.service;

import com.example.crudmysql.model.BookOrder;
import com.example.crudmysql.model.CartItem;
import com.example.crudmysql.model.OrderItem;
import com.example.crudmysql.repository.OrderRepository;
import com.example.crudmysql.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public BookOrder createOrderFromCart(List<CartItem> cartItems, String customerName, String customerEmail, String customerPhone, String shippingAddress) {
        BookOrder order = new BookOrder();
        order.setOrderDate(LocalDateTime.now());
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);
        order.setCustomerPhone(customerPhone);
        order.setShippingAddress(shippingAddress);
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setBook(productRepository.findById(ci.getProduct().getId()).orElse(ci.getProduct()));
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(BigDecimal.valueOf(ci.getProduct().getPrice()));
            // set order on item before adding
            oi.setOrder(order);
            order.addItem(oi);

            total = total.add(oi.getPrice().multiply(BigDecimal.valueOf(oi.getQuantity())));
            // Update stock
            ci.getProduct().setStockQuantity(ci.getProduct().getStockQuantity() - ci.getQuantity());
            productRepository.save(ci.getProduct());
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}
