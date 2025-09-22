package com.example.nyangtodac_domain.cat.infrastructure.jpa;

import com.example.nyangtodac_domain.cat.domain.Cat;
import com.example.nyangtodac_domain.cat.domain.EquippedItems;
import com.example.nyangtodac_domain.cat.domain.Item;
import com.example.nyangtodac_domain.product.infrastructure.jpa.ProductItemEntity;
import com.example.nyangtodac_domain.user.infrastructure.jpa.UserEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import lombok.Getter;

@Entity
@Getter
public class CatEntity {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private UserEntity userEntity;

    @Column(nullable = false)
    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemEntity> itemEntities = new ArrayList<>();

    protected CatEntity() {
    }

    public CatEntity(UserEntity userEntity, String name) {
        this.userEntity = userEntity;
        this.name = name;
    }

    public Cat toDomain() {
        List<Item> items = itemEntities.stream().map(ItemEntity::toDomain).toList();
        return new Cat(userEntity.toDomain(), name, items, new EquippedItems(items));
    }

    public ItemEntity purchaseItem(ProductItemEntity productItemEntity) {
        Optional<ItemEntity> findItem = itemEntities.stream()
            .filter(i -> i.getProductId().equals(productItemEntity.getId())).findFirst();
        /** 문제 부분 {@link ItemEntity#productId} */

        if (findItem.isPresent()) {
            throw new RuntimeException("이미 소유중인 아이템 입니다.");
        }

        Integer price = productItemEntity.getPrice();

        if (price > userEntity.getPoint()) {
            throw new RuntimeException("포인트가 부족합니다.");
        }

        userEntity.spendPoints(price);

        ItemEntity itemEntity = new ItemEntity(productItemEntity.getId());

        itemEntities.add(itemEntity);
        return itemEntity;
    }

    public ItemEntity getItem(Long itemId) {
        return itemEntities.stream().filter(i -> i.getId().equals(itemId)).findFirst().orElse(null);
    }

    public void applyEquippedItems(EquippedItems equippedItems) {
        Set<Long> equippedIds = equippedItems.getEquippedItems()
                .stream()
                .map(ItemEntity::getId)
                .collect(Collectors.toSet());

        for (ItemEntity owned : this.itemEntities) {
            owned.equip(equippedIds.contains(owned.getId()));
        }
    }

    public void rename(String name) {
        this.name = name;
    }
}