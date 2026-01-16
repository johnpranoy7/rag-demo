package com.vfu.ragdemo.service;

import com.vfu.ragdemo.KnowledgeRepository;
import com.vfu.ragdemo.entity.KnowledgeEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RagService {

    private final KnowledgeRepository repo;

    public List<KnowledgeEntity> findRelevant(String question) {

        String q = question.toLowerCase();

        // Super simple Phase-1 matching
        return repo.findAll().stream()
                .filter(k ->
                        k.getText().toLowerCase().contains(q) ||
                                q.contains("check") && k.getSource().equals("policy") ||
                                q.contains("pet") && k.getSource().equals("policy") ||
                                q.contains("parking") && k.getSource().equals("policy")
                )
                .limit(3)
                .toList();
    }
}
