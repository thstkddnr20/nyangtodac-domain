package com.example.nyangtodac_domain.product.infrastructure;

import com.example.nyangtodac_domain.product.infrastructure.jpa.ProductItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItemEntity, Long> {

}
