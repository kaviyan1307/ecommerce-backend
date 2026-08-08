package com.ecommerce.service;



	import org.json.JSONObject;
	import org.springframework.beans.factory.annotation.Value;
	import org.springframework.stereotype.Service;

	import com.razorpay.Order;
	import com.razorpay.RazorpayClient;

	@Service
	public class RazorpayService {

	    @Value("${razorpay.key.id}")
	    private String keyId;

	    @Value("${razorpay.key.secret}")
	    private String keySecret;

	    public String createOrder(Integer amount) throws Exception {

	        RazorpayClient razorpay =
	                new RazorpayClient(keyId, keySecret);

	        JSONObject orderRequest = new JSONObject();

	        orderRequest.put("amount", amount * 100);

	        orderRequest.put("currency", "INR");

	        orderRequest.put("receipt", "order_rcptid_11");

	        Order order = razorpay.orders.create(orderRequest);

	        return order.toString();

	    }

	

}
