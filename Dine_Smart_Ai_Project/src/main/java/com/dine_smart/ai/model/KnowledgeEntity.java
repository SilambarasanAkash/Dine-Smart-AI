package com.dine_smart.ai.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name ="restaurant_knowledge")
@Data
public class KnowledgeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "category")
    private String category;

    @Column(name = "itemType")
    private String itemType;

    @Column(name = "available")
    private String available;

    @Column(name = "price")
    private Double price;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "vector(768)")
    private double[]  embedding;


}
