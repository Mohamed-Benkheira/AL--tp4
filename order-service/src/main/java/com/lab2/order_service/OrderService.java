package com.lab2.order_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired private RestTemplate restTemplate;
    @Autowired private OrderRepository orderRepository;

    private static final String USER_URL    = "http://localhost:8081/users/";
    private static final String PRODUCT_URL = "http://localhost:8082/products/";

    public Order placeOrder(Long userId, Long productId, int qty) {
        // Will throw exception if user doesn't exist (404)
        restTemplate.getForObject(USER_URL + userId, Object.class);

        // Will throw exception if product doesn't exist (404)
        restTemplate.getForObject(PRODUCT_URL + productId, Object.class);

        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(qty);
        order.setStatus("PLACED");
        return orderRepository.save(order);
    }
}