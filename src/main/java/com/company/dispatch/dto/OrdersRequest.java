package com.company.dispatch.dto;

import com.company.dispatch.model.Order;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrdersRequest {

    @NotEmpty
    @Valid
    private List<Order> orders;
}
