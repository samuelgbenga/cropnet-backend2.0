package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.Review;

public interface ReviewRepo extends JpaRepository<Review, Long> {
    
}
