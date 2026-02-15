package com.company.dispatch.repository;

import com.company.dispatch.model.Order;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;


@Repository
public class InMemoryOrderRepository implements OrderRepository{

    private final ConcurrentHashMap<String, Order> orderStore = new ConcurrentHashMap<>();
    @Override
    public void saveAll(List<Order> orders) {
        for (Order order : orders) {
            orderStore.put(order.getOrderId(), order); // upsert behavior
        }
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orderStore.values());
    }

    @Override
    public void clear() {
        orderStore.clear();
    }
}
