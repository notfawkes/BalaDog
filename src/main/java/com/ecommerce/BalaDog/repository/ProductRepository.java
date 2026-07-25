package com.ecommerce.BalaDog.repository;

import com.ecommerce.BalaDog.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
}
