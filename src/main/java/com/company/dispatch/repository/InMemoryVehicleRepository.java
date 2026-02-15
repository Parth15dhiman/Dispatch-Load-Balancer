package com.company.dispatch.repository;

import com.company.dispatch.model.Vehicle;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryVehicleRepository implements VehicleRepository {

    private final ConcurrentHashMap<String, Vehicle> vehicleStore = new ConcurrentHashMap<>();

    @Override
    public void saveAll(List<Vehicle> vehicles) {
        for (Vehicle vehicle : vehicles) {
            vehicleStore.put(vehicle.getVehicleId(), vehicle); // upsert behavior
        }
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicleStore.values());
    }

    @Override
    public void clear() {
        vehicleStore.clear();
    }
}
