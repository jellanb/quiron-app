package com.quirom_app.demo.contoller;


import com.quirom_app.demo.dto.AppointmentRequest;
import com.quirom_app.demo.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public String createAppointment(@RequestBody AppointmentRequest request) {
        service.createAppointment(request);
        return "Cita creada correctamente";
    }
}
