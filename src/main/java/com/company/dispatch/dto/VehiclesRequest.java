package com.company.dispatch.dto;

import com.company.dispatch.model.Vehicle;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class VehiclesRequest {

    @NotEmpty
    @Valid
    private List<Vehicle> vehicles;

}
