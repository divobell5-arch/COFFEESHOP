package com.example.c0ffeeshop;

public class Order {

    private String item;
    private int quantity;
    private long timestamp;

    // Required empty constructor for Firebase
    public Order() {
    }

    public Order(String item, int quantity, long timestamp) {
        this.item = item;
        this.quantity = quantity;
        this.timestamp = timestamp;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
