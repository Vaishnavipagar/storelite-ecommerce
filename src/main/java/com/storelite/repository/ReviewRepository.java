package com.storelite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storelite.entity.Review;

public interface ReviewRepository extends JpaRepository<Review,Long> {

}
