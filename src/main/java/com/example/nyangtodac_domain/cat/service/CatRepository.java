package com.example.nyangtodac_domain.cat.service;

import com.example.nyangtodac_domain.cat.domain.Cat;
import java.util.Optional;

public interface CatRepository {

    Optional<Cat> findById(Long id);

    Cat save(Cat cat);
}
