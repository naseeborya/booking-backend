package com.example.Booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Booking.entity.ServiceItem;

import java.util.List;

public interface ServiceRepository extends JpaRepository<ServiceItem, Long> {

    // Optional: get all services by provider
    List<ServiceItem> findByProviderId(Long providerId);
}
