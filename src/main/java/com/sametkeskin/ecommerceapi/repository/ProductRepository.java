package com.sametkeskin.ecommerceapi.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.ecommerceapi.model.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    boolean existsByProductId(UUID productId);

    Optional<Product> findByProductId(UUID productId);

}
