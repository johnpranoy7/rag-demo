package com.vfu.ragdemo.service;

import org.springframework.stereotype.Service;

@Service
public class EscalationService {

    public boolean shouldEscalate(
            double confidence) {
        return confidence < 0.4;
    }
}

