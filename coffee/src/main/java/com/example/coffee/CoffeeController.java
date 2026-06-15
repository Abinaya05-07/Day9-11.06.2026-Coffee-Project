package com.example.coffee;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/coffee")
public class CoffeeController {
    private final CoffeeService service;
    public CoffeeController(CoffeeService service) {

        this.service = service;
    }
    @GetMapping("/get")
    public List<Coffee> getOrders() {
        return service.getOrders();
    }
    @PostMapping("/post")
    public Coffee addOrder(@RequestBody Coffee coffee) {
        return service.addOrder(coffee);
    }
}
