package com.devops.cicd.order;

public class Order {
    private String id;
    private int quantity;
    private double unitPrice;
    private boolean priority;


    public Order(String id, int quantity, double unitPrice, boolean priority) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.priority = priority;
    }

    public String getId() { return id; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public boolean isPriority() { return priority; }
}