package com.example.nyangtodac_domain.cat.domain;

import com.example.nyangtodac_domain.cat.infrastructure.jpa.EquipSlot;
import com.example.nyangtodac_domain.cat.infrastructure.jpa.ItemEntity;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//domain service? policy?
public class EquippedItems {

    private final Map<EquipSlot, ItemEntity> equippedItems;

    public EquippedItems(List<ItemEntity> itemEntities) {
        this.equippedItems = itemEntities.stream().filter(ItemEntity::isEquipped)
            .collect(Collectors.toMap(ItemEntity::getSlot, Function.identity()));
    }

    public void equip(ItemEntity itemEntity) {
        //파라미터로 들어온 item은 이미 Cat이 가진 item이라고 검증이 된 상태
        equippedItems.remove(itemEntity.getSlot());
        equippedItems.put(itemEntity.getSlot(), itemEntity);
    }

    public void unEquip(ItemEntity itemEntity) {
        equippedItems.remove(itemEntity.getSlot());
    }

    public List<ItemEntity> getEquippedItems() {
        return equippedItems.values().stream().toList();
    }
}
