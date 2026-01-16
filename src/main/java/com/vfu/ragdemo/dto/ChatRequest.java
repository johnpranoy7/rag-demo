package com.vfu.ragdemo.dto;

import lombok.Data;

@Data
public class ChatRequest {

    private String reservationId;
    private String lastName;
    private String message;
}

