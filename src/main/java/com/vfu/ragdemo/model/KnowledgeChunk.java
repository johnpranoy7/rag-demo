package com.vfu.ragdemo.model;

import lombok.Data;

import java.util.List;

@Data
public class KnowledgeChunk {
    private String id;
    private String text;
    private List<Double> embedding;
    private String source;
}

