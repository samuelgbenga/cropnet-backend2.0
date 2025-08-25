package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
    
}
