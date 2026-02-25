package com.dine_smart.ai.repository;

import com.dine_smart.ai.model.KnowledgeEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnowledgeRepository extends JpaRepository<KnowledgeEntity, Long> {

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO restaurant_knowledge 
        (title, category, item_type, price, content, embedding, available)
        VALUES (:title, :category, :itemType, :price, :content, CAST(:embedding AS vector), :available)
        """, nativeQuery = true)
    void insertKnowledge(
            @Param("title") String title,
            @Param("category") String category,
            @Param("itemType") String itemType,
            @Param("price") Double price,
            @Param("content") String content,
            @Param("embedding") String embedding,
            @Param("available") String available
    );


    @Query(value = """
    SELECT id,
           title,
           category,
           item_type,
           price,
           content,
           1 - (embedding <=> CAST(:embedding AS vector))::double precision AS similarity
    FROM restaurant_knowledge
    ORDER BY similarity DESC
    """, nativeQuery = true)
    List<Object[]> searchSimilar(@Param("embedding") String embedding);




}

