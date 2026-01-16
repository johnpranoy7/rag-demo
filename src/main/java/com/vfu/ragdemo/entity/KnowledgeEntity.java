package com.vfu.ragdemo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "knowledge")
public class KnowledgeEntity {

    @Id
    private String id;

    @Column(length = 4000)
    private String text;

    private String source;

    // store embedding as JSON string
    @Lob
    @Column(columnDefinition = "CLOB")
    private String embeddingJson;
}

