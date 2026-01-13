package com.teleport.smartload.model;

import java.util.List;

public class OptimizeRequest {
    private Truck truck;
    private List<Order> orders;

    public Truck getTruck() { return truck; }
    public List<Order> getOrders() { return orders; }
}
