
	
package com.ecommerce.controller;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;
	import com.ecommerce.dto.PaymentRequest;
	import com.ecommerce.service.RazorpayService;

	@RestController
	@RequestMapping("/payment")
	@CrossOrigin(origins = "http://localhost:5173")
	public class RazorpayController {

	    @Autowired
	    private RazorpayService razorpayService;


	    @PostMapping("/create-order")
	    public String createOrder(@RequestBody PaymentRequest request) throws Exception {

	        return razorpayService.createOrder(request.getAmount());

	    }

	

}
