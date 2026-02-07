package com.quirom_app.demo.service;

import com.quirom_app.demo.dto.AppointmentRequest;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    public void createAppointment(AppointmentRequest request) {
        System.out.println("Nueva cita:");
        System.out.println(request.name);
        System.out.println(request.email);
        System.out.println(request.date + " " + request.time);

        // Luego aquí llamaremos a OpenEMR API
    }
}
