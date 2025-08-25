package com.cropnet.mvp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cropnet.mvp.entity.DeviceToken;

public interface DeviceTokenRepo extends JpaRepository<DeviceToken, Long> {
    
}
