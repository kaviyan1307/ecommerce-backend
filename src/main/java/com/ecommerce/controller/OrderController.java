
package com.ecommerce.controller;



	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;
	import com.ecommerce.dto.CheckoutRequest;
	import com.ecommerce.entity.Orders;
	import com.ecommerce.service.OrderService;

	@RestController
	@RequestMapping("/orders")
	public class OrderController {

	    @Autowired
	    private OrderService orderService;

	    // Place Order
	    @PostMapping
	    public Orders placeOrder(@RequestBody Orders order) {
	        return orderService.placeOrder(order);
	    }

	    // Order History
	    @GetMapping("/{userEmail}")
	    public List<Orders> getOrderHistory(@PathVariable String userEmail) {
	        return orderService.getOrderHistory(userEmail);
	    }
	    @PostMapping("/checkout")
	    public String checkout(@RequestBody CheckoutRequest request) {

	        return orderService.checkout(

	                request.getUserEmail(),

	                request.getAddressId(),

	                request.getSelectedCartIds(),
	                
	                request.getPaymentMethod()

	        );

	    
	    }
	    @GetMapping("/all")
	    public List<Orders> getAllOrders() {
	        return orderService.getAllOrders();
	    }
	    @PutMapping("/{orderId}/status")
	    public Orders updateStatus(@PathVariable Long orderId,
	                               @RequestParam String status) {

	        return orderService.updateOrderStatus(orderId, status);
	    }
	    @DeleteMapping("/{id}")
	    public String deleteOrder(@PathVariable Long id) {

	        orderService.deleteOrder(id);

	        return "Order deleted successfully";
	    }
	}

