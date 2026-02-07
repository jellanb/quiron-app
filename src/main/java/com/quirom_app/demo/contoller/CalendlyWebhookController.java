package com.quirom_app.demo.contoller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.quirom_app.demo.service.CalendlyWebhookService;
import com.quirom_app.demo.util.WebhookSignatureVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/webhooks")
@CrossOrigin(origins = "*")
public class CalendlyWebhookController {

    private final CalendlyWebhookService service;
    private final WebhookSignatureVerifier verifier;
    private final ObjectMapper mapper;
    private final String secret;

    public CalendlyWebhookController(CalendlyWebhookService service,
                                     @Value("${calendly.webhook.secret:}") String secret) {
        this.service = service;
        this.verifier = new WebhookSignatureVerifier();
        this.mapper = new ObjectMapper();
        this.secret = secret;
    }

    @PostMapping("/calendly")
    public ResponseEntity<String> receive(@RequestHeader(value = "X-Calendly-Signature", required = false) String signature,
                                          @RequestBody String payload) {
        try {
            // Manejo de challenge/verification común en webhooks
            Map<String, Object> raw = mapper.readValue(payload, Map.class);
            if (raw.containsKey("challenge")) {
                String challenge = String.valueOf(raw.get("challenge"));
                return ResponseEntity.ok(challenge);
            }

            // Verificar firma si se configuró un secret
            if (secret != null && !secret.isEmpty()) {
                boolean ok = verifier.verify(secret, payload, signature);
                if (!ok) {
                    return ResponseEntity.status(401).body("Invalid signature");
                }
            }

            // Despachar el evento al servicio para procesarlo
            service.handleRawEvent(raw);
            return ResponseEntity.ok("received");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("invalid payload");
        }
    }
}