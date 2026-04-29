package com.example.ss15_bai3.controller;

import com.example.bai3ss15.model.Order;
import com.example.bai3ss15.service.OrderService;
import com.springframework.beans.factory.annotation.Autowired;
import com.springframework.data.domain.Page;
import com.springframework.stereotype.Controller;
import com.springframework.ui.Model;
import com.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model
    ) {

        Long userId = 1L;
        Page<Order> orderPage = orderService.getOrdersByUser(userId, page, size, status, sortBy, direction);
        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", orderPage.getNumber());
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("totalItems", orderPage.getTotalElements());
        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        return "order-list";
    }
}