package com.vfu.ragdemo.service;

import com.vfu.ragdemo.KnowledgeRepository;
import com.vfu.ragdemo.entity.KnowledgeEntity;
import com.vfu.ragdemo.integration.OllamaEmbeddingClient;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class KnowledgeImportService {

    private final KnowledgeRepository repo;
    private final OllamaEmbeddingClient embed;

    public KnowledgeImportService(
            KnowledgeRepository r,
            OllamaEmbeddingClient e) {
        repo = r;
        embed = e;
    }

    @PostConstruct
    public void load() throws Exception {

        if (repo.count() > 0) {
            System.out.println("Knowledge already loaded");
            return;
        }

        // Read list of files from classpath
        var resolver =
                new PathMatchingResourcePatternResolver();

        var resources =
                resolver.getResources("classpath:knowledge/*");

        for (var res : resources) {

            String filename =
                    res.getFilename();

            if (filename.endsWith(".txt")
                    || filename.endsWith(".md")) {

                importResource(res);
            }
        }
    }

    private void importResource(Resource res)
            throws Exception {

        String text;

        try (InputStream is = res.getInputStream()) {

            text = new String(
                    is.readAllBytes(),
                    StandardCharsets.UTF_8);
        }

        String source =
                detectSource(res.getFilename());

        List<Double> vec =
                embed.embed(text);

        KnowledgeEntity e =
                new KnowledgeEntity();

        e.setId(res.getFilename());
        e.setText(text);
        e.setSource(source);
        e.setEmbeddingJson(vec.toString());

        repo.save(e);

        System.out.println(
                "Loaded: " + res.getFilename());
    }


    private String detectSource(String name) {

        name = name.toLowerCase();

        if (name.contains("policy"))
            return "policy";

        if (name.contains("faq")
                || name.contains("reward"))
            return "faq";

        if (name.contains("attraction")
                || name.contains("area")
                || name.contains("local"))
            return "local";

        if (name.contains("support")
                || name.contains("contact"))
            return "support";

        return "general";
    }


}

