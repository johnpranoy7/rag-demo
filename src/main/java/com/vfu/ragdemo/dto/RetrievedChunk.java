package com.vfu.ragdemo.dto;

public record RetrievedChunk(
        String text,
        String source,
        double score
) {}

