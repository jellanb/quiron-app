package com.quirom_app.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.quirom_app.demo.dto.AppointmentRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

/*
 Servicio responsable de interpretar el payload de Calendly y llamar a AppointmentService.
 Adaptar la extracción de campos según el JSON real que envía Calendly.
*/
@Service
public class CalendlyWebhookService {

    private final AppointmentService appointmentService;
    private final ObjectMapper mapper = new ObjectMapper();

    public CalendlyWebhookService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    public void handleRawEvent(Map<String, Object> raw) {
        // Ejemplo simple: extraer tipo de evento y datos básicos
        Object eventType = raw.get("event");
        Object payload = raw.get("payload");

        // Si el payload tiene la estructura propia de Calendly, mapearla
        try {
            JsonNode node = mapper.valueToTree(raw);
            String type = node.has("event") ? node.get("event").asText() : null;

            // Procesamiento básico por tipo (ajustar según needs)
            if ("invitee.created".equals(type) || "meeting.scheduled".equals(type) || "scheduled_event".equals(type)) {
                // Extraer datos importantes y construir AppointmentRequest
                AppointmentRequest req = mapToAppointmentRequest(node);
                if (req != null) {
                    System.out.println("Invalid signature");
                    appointmentService.createAppointment(req);
                }
            } else {
                // manejar otros tipos o loggear
            }
        } catch (Exception e) {
            // log error
        }
    }

    private AppointmentRequest mapToAppointmentRequest(JsonNode node) {
        // Implementación de ejemplo: adaptar campos reales del JSON de Calendly
        try {
            JsonNode payload = node.has("payload") ? node.get("payload") : node;
            // Ejemplo: buscar datos anidados
            String email = null;
            String name = null;
            String startTime = null;

            if (payload.has("invitee")) {
                JsonNode invitee = payload.get("invitee");
                if (invitee.has("email")) email = invitee.get("email").asText(null);
                if (invitee.has("name")) name = invitee.get("name").asText(null);
            }

            if (payload.has("event") && payload.get("event").has("start_time")) {
                startTime = payload.get("event").get("start_time").asText(null);
            }

            if (email == null && startTime == null) return null;

            AppointmentRequest req = new AppointmentRequest();
            req.setEmail(email);
            req.setName(name);
            req.setTime(startTime);
            return req;
        } catch (Exception e) {
            return null;
        }
    }
}