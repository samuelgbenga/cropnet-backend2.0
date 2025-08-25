package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Long> {

    
} 
