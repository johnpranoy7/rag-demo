package com.vfu.ragdemo.util;

import com.vfu.ragdemo.integration.OllamaEmbeddingClient;
import com.vfu.ragdemo.model.KnowledgeChunk;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.util.*;

@Component
public class KnowledgeBase {

    private final OllamaEmbeddingClient embed;

    private final List<KnowledgeChunk> store =
            new ArrayList<>();

    public KnowledgeBase(
            OllamaEmbeddingClient e) {
        embed = e;
    }

    @PostConstruct
    public void init() {

        add("policy1",
                "Check-in is at 4 PM. Early check-in not guaranteed.",
                "policy");

        add("policy2",
                "Parking passes are required and provided at check-in.",
                "policy");

        add("faq1",
                "WiFi password is provided in arrival email.",
                "faq");

        add("area1",
                "The property is 5 minutes from Clearwater Beach.",
                "local");
    }

    private void add(
            String id,
            String text,
            String src) {

        KnowledgeChunk c = new KnowledgeChunk();

        c.setId(id);
        c.setText(text);
        c.setSource(src);
        c.setEmbedding(embed.embed(text));

        store.add(c);
    }

    public List<KnowledgeChunk> all() {
        return store;
    }
}
