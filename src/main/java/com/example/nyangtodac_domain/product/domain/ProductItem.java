package com.example.nyangtodac_domain.product.domain;

import com.example.nyangtodac_domain.cat.infrastructure.jpa.DisplayImage;
import com.example.nyangtodac_domain.cat.infrastructure.jpa.EquipSlot;
import lombok.Getter;

@Getter
public class ProductItem {
    private Long id;
    private String name;
    private Integer price;
    private EquipSlot slot;
    private DisplayImage image;

    public ProductItem(Long id, String name, Integer price, EquipSlot slot, DisplayImage image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.slot = slot;
        this.image = image;
    }
}
