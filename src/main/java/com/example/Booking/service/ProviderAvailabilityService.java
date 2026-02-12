package com.example.Booking.service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Booking.entity.ProviderAvailability;
import com.example.Booking.repository.ProviderAvailabilityRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProviderAvailabilityService {

    private final ProviderAvailabilityRepository availabilityRepository;

    // Save provider availability
    public ProviderAvailability save(ProviderAvailability availability) {
        return availabilityRepository.save(availability);
    }

    // Validate availability before booking
    public void validateAvailability(Long providerId, LocalDateTime appointmentTime) {

        DayOfWeek day = appointmentTime.getDayOfWeek();
        LocalTime time = appointmentTime.toLocalTime();

        List<ProviderAvailability> slots =
                availabilityRepository.findByProviderIdAndDayOfWeek(providerId, day);

        boolean allowed = slots.stream().anyMatch(a ->
                !time.isBefore(a.getStartTime()) &&
                !time.isAfter(a.getEndTime())
        );

        if (!allowed) {
            throw new RuntimeException("Provider not available at this time");
        }
    }
}
