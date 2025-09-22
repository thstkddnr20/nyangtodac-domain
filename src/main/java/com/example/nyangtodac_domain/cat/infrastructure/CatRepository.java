package com.example.nyangtodac_domain.cat.infrastructure;

import com.example.nyangtodac_domain.cat.infrastructure.jpa.CatEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<CatEntity, Long> {

}
