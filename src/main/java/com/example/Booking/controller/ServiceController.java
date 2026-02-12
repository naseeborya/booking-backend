package com.example.Booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.Booking.entity.ServiceItem;
import com.example.Booking.entity.User;
import com.example.Booking.dto.CreateServiceRequest;
import com.example.Booking.dto.UpdateServiceRequest;
import com.example.Booking.repository.UserRepository;
import com.example.Booking.service.ServiceItemService;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceItemService serviceItemService;
    private final UserRepository userRepository;

    @PostMapping
    public ServiceItem createService(@RequestBody CreateServiceRequest request) {
        User provider = userRepository.findById(request.getProviderId())
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        ServiceItem service = ServiceItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .provider(provider)
                .build();

        return serviceItemService.createService(service);
    }

    @GetMapping
    public List<ServiceItem> getAllServices() {
        return serviceItemService.getAllServices();
    }

    @GetMapping("/{id}")
    public ServiceItem getServiceById(@PathVariable Long id) {
        return serviceItemService.getServiceById(id);
    }

    @PutMapping("/{id}")
    public ServiceItem updateService(@PathVariable Long id, @RequestBody UpdateServiceRequest request) {
        User provider = userRepository.findById(request.getProviderId())
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        ServiceItem updatedService = ServiceItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .provider(provider)
                .build();

        return serviceItemService.updateService(id, updatedService);
    }

    @PatchMapping("/{id}")
public ServiceItem patchService(@PathVariable Long id, @RequestBody UpdateServiceRequest request) {
    ServiceItem updatedService = ServiceItem.builder()
            .name(request.getName())
            .description(request.getDescription())
            .price(request.getPrice())
            .provider(request.getProviderId() != null
                    ? userRepository.findById(request.getProviderId())
                        .orElseThrow(() -> new RuntimeException("Provider not found"))
                    : null)
            .build();

    return serviceItemService.patchService(id, updatedService);
}


    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Long id) {
        serviceItemService.deleteService(id);
        return "Service deleted successfully";
    }
}
