package com.ecommerce.controller;



	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.ecommerce.entity.Cart;
	import com.ecommerce.service.CartService;

	@RestController
	@RequestMapping("/cart")
	public class CartController {

	    @Autowired
	    private CartService cartService;

	    // Add Product to Cart
	    @PostMapping
	    public Cart addToCart(@RequestBody Cart cart) {
	        return cartService.addToCart(cart);
	    }

	    // Get User Cart
	    @GetMapping("/{userEmail}")
	    public List<Cart> getUserCart(@PathVariable String userEmail) {
	        return cartService.getUserCart(userEmail);
	    }

	    // Update Quantity
	    @PutMapping("/{id}")
	    public Cart updateQuantity(@PathVariable Long id,
	                               @RequestBody Cart cart) {
	        return cartService.updateQuantity(id, cart);
	    }

	    // Remove Product from Cart
	    @DeleteMapping("/{id}")
	    public String removeFromCart(@PathVariable Long id) {
	        cartService.removeFromCart(id);
	        return "Product removed from cart successfully";
	    }
	}


