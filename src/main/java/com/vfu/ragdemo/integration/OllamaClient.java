package com.vfu.ragdemo.integration;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OllamaClient {

    private final RestTemplate rest =
            new RestTemplate();

    private final String URL =
            "http://localhost:11434/api/generate";

    public String ask(String prompt) {

        OllamaRequest req = new OllamaRequest();
        req.setModel("mistral");
        req.setPrompt(prompt);
        req.setStream(false);

        var res = rest.postForEntity(
                URL, req, OllamaResponse.class);

        return res.getBody().getResponse();
    }
}

