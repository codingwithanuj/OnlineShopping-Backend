package com.shoppe.orderservice.service;

import com.shoppe.orderservice.model.Order;
import com.shoppe.orderservice.repository.OrderRepository;
import com.shoppe.orderservice.exception.OrderNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(Long userId) {
        // Later: call CartService for real data
        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(101L); // dummy for now
        order.setQuantity(1);
        order.setTotalPrice(500.0);
        order.setOrderStatus("PENDING");

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No orders found for user ID: " + userId);
        }
        return orders;
    }

    @Override
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order with ID " + orderId + " not found"));
        order.setOrderStatus(status);
        return orderRepository.save(order);
    }
}
