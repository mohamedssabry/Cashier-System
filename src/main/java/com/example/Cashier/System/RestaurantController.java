package com.example.Cashier.System;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    @GetMapping("/menu")
    public List<MenuItem> getMenu() {
        return service.getMenu();
    }

    @PostMapping("/order")
    public Order order(@RequestBody OrderRequest request) {
        return service.makeOrder(request);
    }

    @PostMapping("/checkout")
    public Order checkout() {
        return service.checkoutOrder();
    }

    @GetMapping("/receipt")
    public Order receipt() {
        return service.getReceipt();
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return service.getOrders();
    }


    
  
}


/*  

Get Menu: http://localhost:8080/menu
Post Order: http://localhost:8080/order
Get Receipt: http://localhost:8080/receipt

*/
