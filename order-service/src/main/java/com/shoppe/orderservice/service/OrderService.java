

package com.shoppe.orderservice.service;

import java.util.List;

import com.shoppe.orderservice.model.Order;

public interface OrderService {
	
	    Order createOrder(Long userId);
	    List<Order> getOrdersByUserId(Long userId);
	    Order updateOrderStatus(Long orderId, String status);

}
