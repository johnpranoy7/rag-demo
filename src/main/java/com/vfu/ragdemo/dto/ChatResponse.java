package com.vfu.ragdemo.dto;

import lombok.Data;

@Data
public class ChatResponse {

    private String answer;
    private double confidence;
    private boolean escalated;
    private String contextUsed;
}

