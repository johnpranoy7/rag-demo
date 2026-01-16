package com.vfu.ragdemo.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class KnowledgeService {

    private final Map<String, String> answers =
            new HashMap<>();

    public KnowledgeService() {

        answers.put("CHECK_IN",
                "Standard check-in time is 4 PM. " +
                        "Early check-in cannot be guaranteed.");

        answers.put("PARKING",
                "Each unit includes one free parking space.");

        answers.put("PET_POLICY",
                "Pets are allowed only in designated units.");

        answers.put("CANCELLATION",
                "Cancellations must be made 7 days prior.");

        answers.put("LOCATION",
                "The property address is provided in your confirmation email.");
    }

    public String getAnswer(String intent) {
        return answers.get(intent);
    }
}

