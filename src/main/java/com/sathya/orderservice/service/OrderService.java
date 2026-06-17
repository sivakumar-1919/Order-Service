package com.sathya.orderservice.service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.orderservice.entity.Order;
import com.sathya.orderservice.entity.OrderItem;
import com.sathya.orderservice.repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository ;
   
//	PLACE ORDER
	public Order placeOrder(Order order) {
		
		order.setOrderDate(
			    LocalDateTime.now(ZoneId.of("Asia/Kolkata"))
			);

	        double totalAmount = 0.0;

	        for (OrderItem item : order.getOrderItems()) {

	            item.setOrder(order);

	            double subtotal =
	                    item.getPrice() * item.getQuantity();

	            item.setSubtotal(subtotal);

	            totalAmount += subtotal;
	        }

	        order.setTotalAmount(totalAmount);

	        return orderRepository.save(order);
	    }
	
//    GET ALL ORDERS 
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

//	GET ORDER BY ORDER ID 
	public Optional<Order> getOrderById(String orderId) {
		  return orderRepository.findById(orderId);
	}

//	get orders by user id 
	public List<Order> getOrderByuserId(Integer userId) {
		return orderRepository.findByUserId(userId);
	}

//	delete order by orderid
	public void deleteOrderByOrderId(String orderId) {
		orderRepository.deleteById(orderId);
		
	}
 
}

