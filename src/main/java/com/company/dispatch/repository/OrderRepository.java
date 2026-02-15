package com.company.dispatch.repository;

import com.company.dispatch.model.Order;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface OrderRepository {

    void saveAll(List<Order> orders);

    List<Order> findAll();

    void clear();
}
