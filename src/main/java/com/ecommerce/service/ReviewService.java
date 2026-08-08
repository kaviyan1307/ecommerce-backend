
	package com.ecommerce.service;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.ecommerce.entity.Review;
	import com.ecommerce.repository.ReviewRepository;

	@Service
	public class ReviewService {

	    @Autowired
	    private ReviewRepository reviewRepository;

	    // Add Review
	    public Review addReview(Review review) {

	        return reviewRepository.save(review);

	    }

	    // Get Reviews By Product
	    public List<Review> getReviews(Long productId) {

	        return reviewRepository.findByProductId(productId);

	    }
	    public double getAverageRating(Long productId) {

	        List<Review> reviews = reviewRepository.findByProductId(productId);

	        if (reviews.isEmpty()) {
	            return 0;
	        }

	        double total = 0;

	        for (Review review : reviews) {

	            total += review.getRating();

	        }

	        return total / reviews.size();

	    }

	

}
