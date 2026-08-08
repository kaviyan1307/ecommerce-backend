package com.ecommerce.service;


	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.ecommerce.entity.Cart;
	import com.ecommerce.repository.CartRepository;

	@Service
	public class CartService {

	    @Autowired
	    private CartRepository cartRepository;

	    // Add Product to Cart
	    public Cart addToCart(Cart cart) {
	        return cartRepository.save(cart);
	    }

	    // Get User Cart
	    public List<Cart> getUserCart(String userEmail) {
	        return cartRepository.findByUserEmail(userEmail);
	    }

	    // Update Quantity
	    public Cart updateQuantity(Long id, Cart cart) {

	        Cart existing = cartRepository.findById(id).orElseThrow();

	        existing.setQuantity(cart.getQuantity());

	        return cartRepository.save(existing);
	    }

	    // Remove Product
	    public void removeFromCart(Long id) {
	        cartRepository.deleteById(id);
	    }
	}

