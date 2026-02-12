package com.example.Booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Booking.entity.Appointment;
import com.example.Booking.entity.AppointmentStatus;
import com.example.Booking.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final ProviderAvailabilityService availabilityService;

    // Book an appointment
    public Appointment bookAppointment(Appointment appointment) {

        Long providerId = appointment.getProvider().getId();

        // 1️⃣ Check provider availability (day & time)
        availabilityService.validateAvailability(
                providerId,
                appointment.getAppointmentTime()
        );

        // 2️⃣ Check double booking (same provider + same time)
        List<Appointment> conflicts =
                appointmentRepository.findByProviderIdAndAppointmentTime(
                        providerId,
                        appointment.getAppointmentTime()
                );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Time slot already booked");
        }

        // 3️⃣ Save appointment
        appointment.setStatus(AppointmentStatus.BOOKED);
        return appointmentRepository.save(appointment);
    }

    public Appointment getAppointment(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public void cancelAppointment(Long id) {
        Appointment appointment = getAppointment(id);
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }
}

