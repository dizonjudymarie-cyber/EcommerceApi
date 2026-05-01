package com.ws101.dizoncolele.EcommerceApi.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * OrderItem represents a product inside an order.
 * Each OrderItem belongs to ONE Order and ONE Product.
 */
@Entity
@Table(name = "order_items")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    /**
     * Many OrderItems belong to ONE Order
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    /**
     * Many OrderItems can reference ONE Product
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
}