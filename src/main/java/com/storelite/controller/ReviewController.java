package com.storelite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storelite.entity.Review;
import com.storelite.service.ReviewService;

@RestController

@RequestMapping("/reviews")

@CrossOrigin("*")
public class ReviewController {
	@Autowired
    ReviewService service;

    @PostMapping
    public Review saveReview(
            @RequestBody Review review) {

        return service.saveReview(review);
    }

    @GetMapping
    public List<Review> getReviews() {

        return service.getReviews();
    }

}
