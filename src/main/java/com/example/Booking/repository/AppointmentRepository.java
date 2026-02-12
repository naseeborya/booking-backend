package com.example.Booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Booking.entity.Appointment;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByProviderIdAndAppointmentTime(Long providerId, LocalDateTime time);
}
