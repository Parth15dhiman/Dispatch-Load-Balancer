package com.company.dispatch.repository;

import com.company.dispatch.model.Vehicle;

import java.util.List;

public interface VehicleRepository {

    void saveAll(List<Vehicle> vehicles);

    List<Vehicle> findAll();

    void clear();
}
