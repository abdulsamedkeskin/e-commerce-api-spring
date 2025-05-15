package com.sametkeskin.ecommerceapi.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sametkeskin.ecommerceapi.model.Category;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByCategoryId(UUID categoryId);

    Optional<Category> findByCategoryId(UUID categoryId);

    boolean existsByCategoryName(String categoryName);
}
