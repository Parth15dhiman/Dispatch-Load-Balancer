package com.company.dispatch.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class DispatchPlan {

    private String vehicleId;
    private int totalLoad;
    private String totalDistance;
    private List<Order> assignedOrders;
}
