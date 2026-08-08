
	package com.ecommerce.controller;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.ecommerce.entity.Review;
	import com.ecommerce.service.ReviewService;

	@RestController
	@RequestMapping("/reviews")
	@CrossOrigin(origins = "http://localhost:5173")
	public class ReviewController {

	    @Autowired
	    private ReviewService reviewService;

	    // Add Review
	    @PostMapping
	    public Review addReview(@RequestBody Review review) {

	        return reviewService.addReview(review);

	    }

	    // Get Reviews of a Product
	    @GetMapping("/{productId}")
	    public List<Review> getReviews(@PathVariable Long productId) {

	        return reviewService.getReviews(productId);

	    }
	    @GetMapping("/{productId}/average")
	    public double getAverageRating(@PathVariable Long productId) {

	        return reviewService.getAverageRating(productId);

	    }

	

}
