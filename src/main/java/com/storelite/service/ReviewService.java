package com.storelite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.storelite.entity.Review;
import com.storelite.repository.ReviewRepository;

@Service

public class ReviewService {
	 @Autowired
	    ReviewRepository repo;

	    public Review saveReview(
	            Review review) {

	        return repo.save(review);
	    }

	    public List<Review> getReviews() {

	        return repo.findAll();
	    }

}
