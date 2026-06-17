package com.sathya.orderservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.orderservice.entity.Order;
import com.sathya.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {
     
	@Autowired
	private OrderService orderService ;
	
//	place order
	@PostMapping("/place")
	public ResponseEntity<Order> placeOrder(@RequestBody Order order){
		
		  Order saveOrder  = orderService.placeOrder(order);
		  
		  return ResponseEntity.ok(saveOrder);
	}	  
	
//	get all orders
	@GetMapping("/getall")
    public ResponseEntity<List<Order>> getAllOrders(){
    	
			 List<Order> orders = orderService.getAllOrders();
			 
			 return ResponseEntity.ok(orders);
			 
		  }
	
//	get order by orderid
	 @GetMapping("/{orderId}")
	    public ResponseEntity<Optional<Order>> getOrderById(
	            @PathVariable String orderId) {

	        Optional<Order> order = orderService.getOrderById(orderId);

	        return ResponseEntity.ok(order);
	    }
	 
//	 get orders by user id 
	 @GetMapping("/user/{userId}")
	 public ResponseEntity<List<Order>> gerOrdersByUserId(@PathVariable Integer userId){
		 List<Order> orders = orderService.getOrderByuserId(userId);
		 return ResponseEntity.ok(orders);
	 }
	 
//	 delete order by orderid
	 @DeleteMapping("/{orderId}")
	 public ResponseEntity<String> deleteOrderByOrderId(@PathVariable String orderId){
		 orderService.deleteOrderByOrderId(orderId);
		 return ResponseEntity.ok("Order Deleted Successfully");
	 }
}
