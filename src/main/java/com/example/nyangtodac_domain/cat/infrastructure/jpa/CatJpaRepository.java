package com.example.nyangtodac_domain.cat.infrastructure.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CatJpaRepository extends JpaRepository<CatEntity, Long> {

}
