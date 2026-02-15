package com.company.dispatch.service;

import com.company.dispatch.model.Order;
import com.company.dispatch.model.Priority;
import com.company.dispatch.model.Vehicle;
import com.company.dispatch.repository.InMemoryOrderRepository;
import com.company.dispatch.repository.InMemoryVehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DispatchOptimizationServiceTest {

    private DispatchOptimizationService optimizationService;
    private InMemoryOrderRepository orderRepository;
    private InMemoryVehicleRepository vehicleRepository;

    @BeforeEach
    void setup() {
        orderRepository = new InMemoryOrderRepository();
        vehicleRepository = new InMemoryVehicleRepository();
        optimizationService = new DispatchOptimizationServiceImpl(orderRepository, vehicleRepository);
    }

    @Test
    void highPriorityOrdersShouldBeAssignedFirst() {

        Order high = new Order();
        high.setOrderId("O1");
        high.setLatitude(28.6);
        high.setLongitude(77.2);
        high.setPackageWeight(10);
        high.setPriority(Priority.HIGH);

        Order low = new Order();
        low.setOrderId("O2");
        low.setLatitude(28.6);
        low.setLongitude(77.2);
        low.setPackageWeight(10);
        low.setPriority(Priority.LOW);

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId("V1");
        vehicle.setCapacity(10);
        vehicle.setCurrentLatitude(28.6);
        vehicle.setCurrentLongitude(77.2);

        orderRepository.saveAll(List.of(high, low));
        vehicleRepository.saveAll(List.of(vehicle));

        var plan = optimizationService.generateDispatchPlan();

        assertEquals(1, plan.get(0).getAssignedOrders().size());
        assertEquals("O1", plan.get(0).getAssignedOrders().get(0).getOrderId());
    }

    @Test
    void orderExceedingCapacityShouldNotBeAssigned() {

        Order order = new Order();
        order.setOrderId("O1");
        order.setLatitude(28.6);
        order.setLongitude(77.2);
        order.setPackageWeight(50);
        order.setPriority(Priority.HIGH);

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId("V1");
        vehicle.setCapacity(20);
        vehicle.setCurrentLatitude(28.6);
        vehicle.setCurrentLongitude(77.2);

        orderRepository.saveAll(List.of(order));
        vehicleRepository.saveAll(List.of(vehicle));

        var plan = optimizationService.generateDispatchPlan();

        assertTrue(plan.get(0).getAssignedOrders().isEmpty());
    }
}
