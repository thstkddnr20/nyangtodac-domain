package com.example.nyangtodac_domain.cat.domain;

import com.example.nyangtodac_domain.cat.infrastructure.jpa.EquipSlot;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//domain service? policy?
public class EquippedItems {

    private final Map<EquipSlot, Item> equippedItems;

    public EquippedItems(List<Item> items) {
        this.equippedItems = items.stream().filter(Item::isEquipped)
            .collect(Collectors.toMap(Item::getSlot, Function.identity()));
    }

    public void equip(Item item) {
        Item remove = equippedItems.remove(item.getSlot());
        if (remove != null) {
            remove.equip(false);
        }
        item.equip(true);
        equippedItems.put(item.getSlot(), item);
    }

    public void unEquip(Item item) {
        Item remove = equippedItems.remove(item.getSlot());
        remove.equip(false);
    }

    public List<Item> getEquippedItems() {
        return equippedItems.values().stream().toList();
    }
}
