package com.example.crudmysql.controller;

import com.example.crudmysql.model.BookOrder;
import com.example.crudmysql.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/admin/orders")
public class OrderAdminController {

    private final OrderRepository orderRepository;

    public OrderAdminController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "admin_orders";
    }

    @GetMapping("/{id}")
    public String viewOrder(@PathVariable Integer id, Model model) {
        Optional<BookOrder> opt = orderRepository.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/admin/orders";
        }
        model.addAttribute("order", opt.get());
        return "order_detail";
    }
}

