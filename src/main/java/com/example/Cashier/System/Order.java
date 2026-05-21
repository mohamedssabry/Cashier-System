package com.example.Cashier.System;

public class Order {

    private java.util.List<OrderItem> items = new java.util.ArrayList<>();
    private double totalPrice;

    public Order() {
    }

    public Order(java.util.List<OrderItem> items) {
        this.items = items;
        recalculateTotal();
    }

    public java.util.List<OrderItem> getItems() {
        return items;
    }

    public void setItems(java.util.List<OrderItem> items) {
        this.items = items;
        recalculateTotal();
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
        this.totalPrice += item.getTotalPrice();
    }

    private void recalculateTotal() {
        this.totalPrice = 0;
        for (OrderItem item : items) {
            this.totalPrice += item.getTotalPrice();
        }
    }
}
