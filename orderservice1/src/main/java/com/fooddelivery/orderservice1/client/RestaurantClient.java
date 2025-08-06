package com.fooddelivery.orderservice1.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    @GetMapping("/restaurants/{restaurantId}/menu-items/{menuItemId}")
    MenuItemDTO getMenuItem(@PathVariable("restaurantId") Long restaurantId,
                            @PathVariable("menuItemId") Long menuItemId);
}
