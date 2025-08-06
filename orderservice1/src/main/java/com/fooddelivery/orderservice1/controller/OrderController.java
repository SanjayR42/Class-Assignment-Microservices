package com.fooddelivery.orderservice1.controller;

import com.fooddelivery.orderservice1.client.RestaurantClient;
import com.fooddelivery.orderservice1.client.MenuItemDTO;
import com.fooddelivery.orderservice1.entity.*;
import com.fooddelivery.orderservice1.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private RestaurantClient restaurantClient;

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        double total = 0.0;
        for (OrderItem item : order.getItems()) {
            MenuItemDTO menuItem = restaurantClient.getMenuItem(1L, item.getMenuItemId());
            item.setPrice(menuItem.getPrice());
            item.setOrder(order);
            total += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.PLACED);
        return orderRepo.save(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orderRepo.findById(id).orElse(null);
    }

    @GetMapping("/customer/{customerName}")
    public List<Order> getOrdersByCustomer(@PathVariable String customerName) {
        return orderRepo.findByCustomerName(customerName);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestBody String status) {
        Order order = orderRepo.findById(id).orElse(null);
        if (order != null) {
            order.setStatus(OrderStatus.valueOf(status));
            return orderRepo.save(order);
        }
        return null;
    }
}
