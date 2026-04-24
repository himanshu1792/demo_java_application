package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.DiscountService;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final DiscountService discountService;

    @Autowired
    public OrderController(OrderService orderService, DiscountService discountService) {
        this.orderService = orderService;
        this.discountService = discountService;
    }

    @GetMapping("/sorted")
    public List<Order> sorted() {
        return orderService.sortedByAmountDescending();
    }

    @GetMapping("/group-by-status")
    public Map<String, List<Order>> groupByStatus() {
        return orderService.groupByStatus();
    }

    @GetMapping("/status-label/{status}")
    public String statusLabel(@PathVariable String status) {
        return orderService.statusLabel(status);
    }

    @GetMapping("/discount/{tier}")
    public BigDecimal discount(@PathVariable String tier) {
        return discountService.discountRate(tier);
    }

    @GetMapping("/shipping")
    public String shipping(@RequestParam int weight) {
        return discountService.shippingBand(weight);
    }
}
