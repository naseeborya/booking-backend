package com.example.Booking.repository;

import java.time.DayOfWeek;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Booking.entity.ProviderAvailability;

public interface ProviderAvailabilityRepository
        extends JpaRepository<ProviderAvailability, Long> {

    List<ProviderAvailability> findByProviderIdAndDayOfWeek(
            Long providerId,
            DayOfWeek dayOfWeek
    );
}
