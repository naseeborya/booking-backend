package com.example.Booking.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Booking.dto.AvailabilityRequest;
import com.example.Booking.entity.ProviderAvailability;
import com.example.Booking.entity.User;
import com.example.Booking.repository.UserRepository;
import com.example.Booking.service.ProviderAvailabilityService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/availability")
@RequiredArgsConstructor
public class ProviderAvailabilityController {

    private final ProviderAvailabilityService availabilityService;
    private final UserRepository userRepository;

    @PostMapping
    public ProviderAvailability addAvailability(
            @RequestBody AvailabilityRequest request
    ) {
        User provider = userRepository.findById(request.getProviderId())
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        ProviderAvailability availability = ProviderAvailability.builder()
                .provider(provider)
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        return availabilityService.save(availability);
    }
}
