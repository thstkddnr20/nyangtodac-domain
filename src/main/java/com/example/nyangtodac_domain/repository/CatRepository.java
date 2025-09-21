package com.example.nyangtodac_domain.repository;

import com.example.nyangtodac_domain.domain.cat.Cat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Cat, Long> {

}
