package com.example.coffeeorder;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Coffeeservice {

    private List<String> orders = new ArrayList<>();

    public String orderCoffee(String type) {
        orders.add(type);
        return "Order placed for: " + type;
    }

    public List<String> getOrders() {
        return orders;
    }
}
