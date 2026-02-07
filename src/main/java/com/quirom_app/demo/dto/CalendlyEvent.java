package com.quirom_app.demo.dto;

import java.util.Map;

/*
 DTO genérico para mantener el payload. Opcional: usar clases más específicas
 según la documentación JSON de Calendly.
*/
public class CalendlyEvent {
    private String event;
    private Map<String, Object> payload;

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }
}