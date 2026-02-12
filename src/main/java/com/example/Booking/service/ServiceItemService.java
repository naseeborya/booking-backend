package com.example.Booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.Booking.entity.ServiceItem;
import com.example.Booking.entity.User;
import com.example.Booking.repository.ServiceRepository;
import com.example.Booking.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceItemService {

    private final ServiceRepository serviceRepository;
    private final UserRepository userRepository;

    // Create service
    public ServiceItem createService(ServiceItem service) {
        return serviceRepository.save(service);
    }

    // Get all services
    public List<ServiceItem> getAllServices() {
        return serviceRepository.findAll();
    }

    // Get service by ID
    public ServiceItem getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
    }

    // Update service
    public ServiceItem updateService(Long id, ServiceItem updatedService) {
        ServiceItem service = getServiceById(id);

        service.setName(updatedService.getName());
        service.setDescription(updatedService.getDescription());
        service.setPrice(updatedService.getPrice());
        service.setProvider(updatedService.getProvider());

        return serviceRepository.save(service);
    }

    // Partial update (PATCH)
public ServiceItem patchService(Long id, ServiceItem updatedService) {
    ServiceItem service = getServiceById(id);

    if (updatedService.getName() != null) {
        service.setName(updatedService.getName());
    }
    if (updatedService.getDescription() != null) {
        service.setDescription(updatedService.getDescription());
    }
    if (updatedService.getPrice() != null) {
        service.setPrice(updatedService.getPrice());
    }
    if (updatedService.getProvider() != null) {
        service.setProvider(updatedService.getProvider());
    }

    return serviceRepository.save(service);
}


    // Delete service
    public void deleteService(Long id) {
        ServiceItem service = getServiceById(id);
        serviceRepository.delete(service);
    }
}
