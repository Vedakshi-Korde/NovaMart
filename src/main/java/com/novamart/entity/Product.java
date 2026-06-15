package com.novamart.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private double price;

    private int stock;

    private String category;

    // 👇 Important: who added this product (SELLER / ADMIN)
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;
}