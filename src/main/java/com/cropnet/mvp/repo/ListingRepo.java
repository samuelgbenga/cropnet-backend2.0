package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.Listing;

public interface ListingRepo extends JpaRepository<Listing, Long> {
    
}
