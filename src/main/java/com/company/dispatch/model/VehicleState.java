package com.company.dispatch.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class VehicleState {

    private final Vehicle vehicle;
    private int remainingCapacity;
    private double totalDistance;
    private final List<Order> assignedOrders = new ArrayList<>();

    public VehicleState(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.remainingCapacity = vehicle.getCapacity();
        this.totalDistance = 0.0;
    }

    public boolean canAssign(Order order) {
        return remainingCapacity >= order.getPackageWeight();
    }

    public void assign(Order order, double distance) {
        assignedOrders.add(order);
        remainingCapacity -= order.getPackageWeight();
        totalDistance += distance;
    }

    public int getTotalLoad() {
        return vehicle.getCapacity() - remainingCapacity;
    }
}
