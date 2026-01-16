package com.vfu.ragdemo.integration;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Component
public class OllamaEmbeddingClient {

    private final RestTemplate rest =
            new RestTemplate();

    private final String URL =
            "http://localhost:11434/api/embeddings";

    public List<Double> embed(String text) {

        Map<String,Object> req = new HashMap<>();
        req.put("model", "mistral");
        req.put("prompt", text);

        var res = rest.postForObject(
                URL, req, Map.class);

        return (List<Double>) res.get("embedding");
    }
}
