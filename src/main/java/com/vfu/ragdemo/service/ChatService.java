package com.vfu.ragdemo.service;

import com.vfu.ragdemo.dto.ChatRequest;
import com.vfu.ragdemo.dto.ChatResponse;
import com.vfu.ragdemo.entity.KnowledgeEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final RagService ragService;
    private final LocalLLMService localLLMService;

    public ChatResponse chat(ChatRequest request) {

        // 1. Get context from DB
        List<KnowledgeEntity> chunks =
                ragService.findRelevant(request.getMessage());

        // 2. Build context text
        StringBuilder context = new StringBuilder();

        for (KnowledgeEntity k : chunks) {
            context.append("[SOURCE:")
                    .append(k.getSource())
                    .append("]\n")
                    .append(k.getText())
                    .append("\n\n");
        }

        // 3. Simple grounded prompt
        String prompt =
                "Use ONLY the following context to answer.\n\n" +
                        context +
                        "\nQuestion: " + request.getMessage();

        // 4. Call local LLM
        String answer =
                localLLMService.ask(prompt);

        // 5. Response
        ChatResponse r = new ChatResponse();
        r.setAnswer(answer);
        r.setConfidence(0.70);
        r.setEscalated(false);
        r.setContextUsed(context.toString());

        return r;
    }
}
