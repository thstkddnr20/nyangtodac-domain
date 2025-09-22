package com.example.nyangtodac_domain.cat.domain;

import com.example.nyangtodac_domain.product.domain.ProductItem;
import com.example.nyangtodac_domain.user.domain.User;
import lombok.Getter;

import java.util.List;

@Getter
public class Cat {
    private User owner;
    private String name;
    private List<Item> items;
    private EquippedItems equippedItems;

    public Cat(User owner, String name, List<Item> items, EquippedItems equippedItems) {
        this.owner = owner;
        this.name = name;
        this.items = items;
        this.equippedItems = equippedItems;
    }

    public void purchaseItem(ProductItem productItem) {
        Item item = new Item(productItem.getId(), productItem.getName(), productItem.getSlot(), false);
        items.add(item);
    }
}
