package com.vfu.ragdemo;

import com.vfu.ragdemo.entity.KnowledgeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KnowledgeRepository
        extends JpaRepository<KnowledgeEntity, String> {
}
