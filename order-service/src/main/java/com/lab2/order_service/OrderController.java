package com.lab2.order_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired private OrderService orderService;

    @PostMapping
    public Order placeOrder(@RequestParam Long userId,
                            @RequestParam Long productId,
                            @RequestParam int quantity) {
        return orderService.placeOrder(userId, productId, quantity);
    }
}