package com.example.nyangtodac_domain.domain.cat;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Getter;

@Getter
//domain service? policy?
public class EquippedItems {

    private final Map<EquipSlot, Item> equippedItems;

    protected EquippedItems(List<Item> items) {
        this.equippedItems = items.stream().filter(Item::isUsed)
            .collect(Collectors.toMap(Item::getSlot, Function.identity()));
    }

    public void equip() {

    }

    public void unEquip() {

    }
}
