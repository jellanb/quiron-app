package com.quirom_app.demo.util;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class WebhookSignatureVerifier {

    // Verifica HMAC-SHA256 en hex. Ajustar si Calendly usa otra codificación (base64, prefijo, etc.)
    public boolean verify(String secret, String payload, String signatureHeader) {
        if (secret == null || secret.isEmpty()) return true; // si no hay secret, no verificar
        if (signatureHeader == null || signatureHeader.isEmpty()) return false;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);
            byte[] raw = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            String computed = bytesToHex(raw);
            // usar MessageDigest.isEqual para evitar timing attacks
            return MessageDigest.isEqual(computed.getBytes(StandardCharsets.UTF_8), signatureHeader.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            return false;
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }
}