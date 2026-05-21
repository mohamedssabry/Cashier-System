package com.example.Cashier.System;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    private List<MenuItem> menu = new ArrayList<>();
    private Order currentOrder = new Order();
    private List<Order> orders = new ArrayList<>();

    public RestaurantService() {
        menu.add(new MenuItem(1, "Burger", 50));
        menu.add(new MenuItem(2, "Pizza", 120));
        menu.add(new MenuItem(3, "Pasta", 80));
        menu.add(new MenuItem(4, "Cola", 20));
        menu.add(new MenuItem(5, "Fries", 30));
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public Order makeOrder(OrderRequest request) {
        if (request == null) {
            return currentOrder;
        }

        if (request.getItems() != null && !request.getItems().isEmpty()) {
            for (OrderItemRequest itemRequest : request.getItems()) {
                addItemToOrder(itemRequest.getItemId(), itemRequest.getQuantity());
            }
        } else if (request.getItemId() != null && request.getQuantity() != null) {
            addItemToOrder(request.getItemId(), request.getQuantity());
        }

        return currentOrder;
    }

    public Order checkoutOrder() {
        if (currentOrder.getItems() == null || currentOrder.getItems().isEmpty()) {
            return null;
        }

        Order completed = currentOrder;
        orders.add(completed);
        currentOrder = new Order();
        return completed;
    }

    public Order getReceipt() {
        return currentOrder;
    }

    public List<Order> getOrders() {
        return orders;
    }

    private void addItemToOrder(int itemId, int quantity) {
        for (MenuItem item : menu) {
            if (item.getId() == itemId) {
                OrderItem lineItem = new OrderItem(item.getName(), quantity, item.getPrice() * quantity);
                currentOrder.addItem(lineItem);
                return;
            }
        }
    }


    
}
