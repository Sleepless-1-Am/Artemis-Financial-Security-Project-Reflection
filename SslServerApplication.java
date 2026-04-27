package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SslServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SslServerApplication.class, args);
    }

    @GetMapping(value = "/hash", produces = MediaType.TEXT_HTML_VALUE)
    public String hash() throws NoSuchAlgorithmException {
        String data = "Oziel Aldana | CS 305 | Artemis Financial | checksum demo";

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data.getBytes(StandardCharsets.UTF_8));

        StringBuilder hex = new StringBuilder();
        for (byte b : hashBytes) {
            hex.append(String.format("%02x", b));
        }

        return "<html><body style='font-family:Arial,sans-serif'>"
                + "<h2>Artemis Financial Secure Checksum</h2>"
                + "<p><strong>Original data:</strong> " + data + "</p>"
                + "<p><strong>Algorithm:</strong> SHA-256</p>"
                + "<p><strong>Checksum:</strong> " + hex + "</p>"
                + "</body></html>";
    }
}