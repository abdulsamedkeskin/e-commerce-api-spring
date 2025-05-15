package com.sametkeskin.ecommerceapi.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "product_id", updatable = false, nullable = false)
    private UUID productId;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "product_description", nullable = false)
    private String productDescription;

    @Column(name = "product_stock", nullable = false)
    private int productStock;

    @Column(name = "product_rating", nullable = true)
    private BigDecimal productRating;

    @Column(name = "product_price", nullable = false)
    private BigDecimal productPrice;

    // @Column(name = "product_image_id", nullable = false)
    // private UUID productImageId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_category_id", referencedColumnName = "category_id")
    private Category category;

    // @Column(name = "product_detail_id", nullable = false)
    // private UUID productDetailId;

    @CreationTimestamp
    @Column(name = "product_created_at", updatable = false, nullable = false)
    private LocalDateTime productCreatedAt;

    @UpdateTimestamp
    @Column(name = "product_updated_at", nullable = false)
    private LocalDateTime productUpdatedAt;

}
