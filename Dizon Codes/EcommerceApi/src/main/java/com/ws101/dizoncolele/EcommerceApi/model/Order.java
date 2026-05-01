package com.ws101.dizoncolele.EcommerceApi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * Order entity represents a customer's purchase.
 * One Order contains many OrderItems.
 */
@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    /**
     * One Order → Many OrderItems
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> items;
}