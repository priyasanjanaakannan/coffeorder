package com.example.coffeeorder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class Coffeecontroller {

    @Autowired
    private Coffeeservice service;

    @GetMapping
    public List<String> home() {
        return service.getOrders();
    }

    @GetMapping("/{type}")
    public String orderCoffee(@PathVariable String type) {
        return service.orderCoffee(type);
    }

    @GetMapping("/orders")
    public List<String> getOrders() {
        return service.getOrders();
    }
}