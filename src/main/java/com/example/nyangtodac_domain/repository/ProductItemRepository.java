package com.example.nyangtodac_domain.repository;

import com.example.nyangtodac_domain.domain.product.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {

}
