package com.company.dispatch.service;

import com.company.dispatch.exception.BusinessException;
import com.company.dispatch.model.DispatchPlan;
import com.company.dispatch.model.Order;
import com.company.dispatch.model.Priority;
import com.company.dispatch.repository.OrderRepository;
import com.company.dispatch.repository.VehicleRepository;
import com.company.dispatch.model.VehicleState;
import com.company.dispatch.util.HaversineUtil;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DispatchOptimizationServiceImpl implements DispatchOptimizationService {

    private final OrderRepository orderRepository;
    private final VehicleRepository vehicleRepository;

    public DispatchOptimizationServiceImpl(OrderRepository orderRepository, VehicleRepository vehicleRepository) {
        this.orderRepository = orderRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public List<DispatchPlan> generateDispatchPlan() {

        List<Order> orders = orderRepository.findAll();
        List<VehicleState> vehicles = vehicleRepository.findAll()
                .stream()
                .map(VehicleState::new)
                .collect(Collectors.toList());

        if (orders.isEmpty()) {
            throw new BusinessException("No delivery orders available for dispatch.");
        }

        if (vehicles.isEmpty()) {
            throw new BusinessException("No vehicles available for dispatch.");
        }

        orders.sort(Comparator.comparing(Order::getPriority));

        for (Order order : orders) {
            VehicleState bestVehicle = null;
            double minDistance = Double.MAX_VALUE;

            for (VehicleState vehicle : vehicles) {
                if (!vehicle.canAssign(order)) continue;

                double distance = HaversineUtil.distanceInKm(
                        vehicle.getVehicle().getCurrentLatitude(),
                        vehicle.getVehicle().getCurrentLongitude(),
                        order.getLatitude(),
                        order.getLongitude()
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    bestVehicle = vehicle;
                }
            }

            if (bestVehicle != null) {
                bestVehicle.assign(order, minDistance);
            }
            // else: gracefully skipped
        }

        return vehicles.stream()
                .map(this::toDispatchPlan)
                .collect(Collectors.toList());
    }


    private DispatchPlan toDispatchPlan(VehicleState state) {
        DispatchPlan plan = new DispatchPlan();
        plan.setVehicleId(state.getVehicle().getVehicleId());
        plan.setTotalLoad(state.getTotalLoad());
        plan.setTotalDistance(String.format("%.2f km", state.getTotalDistance()));
        plan.setAssignedOrders(state.getAssignedOrders());
        return plan;
    }
}
