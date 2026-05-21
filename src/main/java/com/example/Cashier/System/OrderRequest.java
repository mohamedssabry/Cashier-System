package com.example.Cashier.System;

public class OrderRequest {

    private Integer itemId;
    private Integer quantity;
    private java.util.List<OrderItemRequest> items;

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public java.util.List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(java.util.List<OrderItemRequest> items) {
        this.items = items;
    }
}
