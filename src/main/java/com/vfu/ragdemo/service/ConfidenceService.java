package com.vfu.ragdemo.service;

import org.springframework.stereotype.Service;

@Service
public class ConfidenceService {

    public double score(String answer,
                        String context) {

        if (answer.toLowerCase()
                .contains("don't have"))
            return 0.15;

        int overlap = 0;

        for (String w : answer.split(" ")) {
            if (context.toLowerCase()
                    .contains(w.toLowerCase()))
                overlap++;
        }

        return Math.min(0.9,
                0.3 + overlap * 0.04);
    }
}

