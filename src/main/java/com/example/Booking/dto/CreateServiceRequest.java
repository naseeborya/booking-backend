package com.example.Booking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateServiceRequest {
    private String name;
    private String description;
    private Double price;
    private Long providerId; // user id of provider
}
