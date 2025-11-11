package com.example.crudmysql.service;

import com.example.crudmysql.model.BookOrder;
import com.example.crudmysql.model.CartItem;

import java.util.List;

public interface OrderService {
    BookOrder createOrderFromCart(List<CartItem> cartItems, String customerName, String customerEmail, String customerPhone, String shippingAddress);
}

