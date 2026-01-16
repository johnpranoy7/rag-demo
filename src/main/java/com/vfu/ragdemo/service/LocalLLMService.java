package com.vfu.ragdemo.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class LocalLLMService {

    private final RestTemplate rest = new RestTemplate();

    private static final String URL =
            "http://localhost:11434/api/generate";

    public String ask(String prompt) {

        Map<String, Object> body = Map.of(
                "model", "mistral",
                "prompt", prompt,
                "stream", false,
                "options", Map.of(
                        "temperature", 0.2
                )
        );

        HttpHeaders h = new HttpHeaders();
        h.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<Map> r =
                rest.postForEntity(URL, new HttpEntity<>(body, h), Map.class);

        return r.getBody().get("response").toString();
    }
}
