package com.fooddelivery.restaurantservice.controller;

import com.fooddelivery.restaurantservice.entity.MenuItem;
import com.fooddelivery.restaurantservice.entity.Restaurant;
import com.fooddelivery.restaurantservice.repository.MenuItemRepository;
import com.fooddelivery.restaurantservice.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private MenuItemRepository menuItemRepo;

    @PostMapping
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant) {
        return restaurantRepo.save(restaurant);
    }

    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepo.findAll();
    }

    @GetMapping("/{id}")
    public Restaurant getRestaurantById(@PathVariable Long id) {
        return restaurantRepo.findById(id).orElse(null);
    }

    @PostMapping("/{id}/menu-items")
    public MenuItem addMenuItem(@PathVariable Long id, @RequestBody MenuItem item) {
        Restaurant restaurant = restaurantRepo.findById(id).orElse(null);
        if (restaurant == null) return null;
        item.setRestaurant(restaurant);
        return menuItemRepo.save(item);
    }

    @GetMapping("/{id}/menu-items")
    public List<MenuItem> getMenuItems(@PathVariable Long id) {
        return menuItemRepo.findByRestaurantId(id);
    }
}
