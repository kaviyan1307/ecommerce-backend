package com.ecommerce.service;



	import java.util.List;
	import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.entity.Orders;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.entity.Cart;

	@Service
	public class OrderService {
		@Autowired
		private ProductRepository productRepository;

		

	    @Autowired
	    private OrderRepository orderRepository;

	    // Place Order
	    public Orders placeOrder(Orders order) {
	        return orderRepository.save(order);
	    }

	    // Get Order History
	    public List<Orders> getOrderHistory(String userEmail) {
	        return orderRepository.findByUserEmail(userEmail);
	    }
	    @Autowired
		private CartRepository cartRepository;
		@Transactional
		public String checkout(String userEmail,Long addressId,List<Long> selectedCartIds,String paymentMethod) {
			System.out.println("Checkout called");
			List<Cart> cartItems = cartRepository.findByUserEmail(userEmail)

			        .stream()

			        .filter(cart -> selectedCartIds.contains(cart.getId()))

			        .toList();

		    for (Cart cart : cartItems) {

		    	Product product = productRepository.findById(cart.getProductId())
		                .orElseThrow(() -> new RuntimeException("Product Not Found"));
		        
		    	 if (product.getQuantity() < cart.getQuantity()) {
		    	        throw new RuntimeException("Insufficient Stock");
		    	    }
		    	 Orders order = new Orders();

		        order.setUserEmail(cart.getUserEmail());
		        order.setProductId(cart.getProductId());
		        order.setProductName(cart.getProductName());
		        order.setPrice(cart.getPrice());
		        order.setQuantity(cart.getQuantity());
		     // ADD HERE
		        order.setStatus("PENDING");
		        order.setPaymentMethod(paymentMethod);

		        System.out.println("Status = " + order.getStatus());

		        System.out.println("Cart Item: " + cart.getProductName());

		        Orders savedOrder = orderRepository.save(order);

		        System.out.println("Saved Order ID: " + savedOrder.getId());
		        orderRepository.save(order);
		        product.setQuantity(product.getQuantity() - cart.getQuantity());
		        
		        productRepository.save(product);
		    }

		    cartRepository.deleteAll(cartItems);

		    return "Order Placed Successfully";
		}
		
		public List<Orders> getAllOrders() {
		    return orderRepository.findAll();
		}
		
		public Orders updateOrderStatus(Long orderId, String status) {

		    Orders order = orderRepository.findById(orderId)
		            .orElseThrow(() -> new RuntimeException("Order Not Found"));

		    order.setStatus(status);

		    return orderRepository.save(order);
		}
		
		public void deleteOrder(Long id) {

		    orderRepository.deleteById(id);

		}
	}


