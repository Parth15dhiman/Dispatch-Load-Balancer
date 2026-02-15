package com.company.dispatch.controller;

import com.company.dispatch.dto.OrdersRequest;
import com.company.dispatch.dto.VehiclesRequest;
import com.company.dispatch.model.DispatchPlan;
import com.company.dispatch.repository.OrderRepository;
import com.company.dispatch.repository.VehicleRepository;
import com.company.dispatch.service.DispatchOptimizationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final OrderRepository orderRepository;
    private final VehicleRepository vehicleRepository;
    private final DispatchOptimizationService optimizationService;

    public DispatchController(OrderRepository orderRepository,
                              VehicleRepository vehicleRepository,
                              DispatchOptimizationService optimizationService) {
        this.orderRepository = orderRepository;
        this.vehicleRepository = vehicleRepository;
        this.optimizationService = optimizationService;
    }

    @PostMapping("/orders")
    public ResponseEntity<?> addOrders(@Valid @RequestBody OrdersRequest request) {
        orderRepository.saveAll(request.getOrders());
        return ResponseEntity.ok(
                Map.of("message", "Delivery orders accepted.", "status", "success")
        );
    }

    @PostMapping("/vehicles")
    public ResponseEntity<?> addVehicles(@Valid @RequestBody VehiclesRequest request) {
        vehicleRepository.saveAll(request.getVehicles());
        return ResponseEntity.ok(
                Map.of("message", "Vehicle details accepted.", "status", "success")
        );
    }

    @GetMapping("/plan")
    public ResponseEntity<?> getDispatchPlan() {
        List<DispatchPlan> plan = optimizationService.generateDispatchPlan();
        return ResponseEntity.ok(Map.of("dispatchPlan", plan));
    }
}
