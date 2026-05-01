package com.ws101.dizoncolele.EcommerceApi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * Category entity represents product grouping.
 * One Category can contain many Products.
 */
@Entity
@Table(name = "categories")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    /**
     * One Category → Many Products
     * Cascade ensures product updates follow category changes
     */
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products;
}