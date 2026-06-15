package com.example.coffee;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class CoffeeService {

    private List<Coffee> orders = new ArrayList<>();

    public Coffee addOrder(Coffee coffee) {
        orders.add(coffee);
        return coffee;
    }

    public List<Coffee> getOrders() {
        return orders;
    }
}