package com.example.nyangtodac_domain.domain.cat;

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
        //파라미터로 들어온 item은 이미 Cat이 가진 item이라고 검증이 된 상태
        equippedItems.remove(item.getSlot());
        equippedItems.put(item.getSlot(), item);
    }

    public void unEquip(Item item) {
        equippedItems.remove(item.getSlot());
    }

    public List<Item> getEquippedItems() {
        return equippedItems.values().stream().toList();
    }
}
