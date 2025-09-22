package com.example.nyangtodac_domain.domain.cat;

import com.example.nyangtodac_domain.domain.product.ProductItem;
import com.example.nyangtodac_domain.domain.user.User;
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
public class Cat {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items = new ArrayList<>();

    protected Cat() {
    }

    public Cat(User user, String name) {
        this.user = user;
        this.name = name;
    }

    public Item purchaseItem(ProductItem productItem) {
        Optional<Item> findItem = items.stream()
            .filter(i -> i.getProductId().equals(productItem.getId())).findFirst();
        /** 문제 부분 {@link Item#productId} */

        if (findItem.isPresent()) {
            throw new RuntimeException("이미 소유중인 아이템 입니다.");
        }

        Integer price = productItem.getPrice();

        if (price > user.getPoint()) {
            throw new RuntimeException("포인트가 부족합니다.");
        }

        user.spendPoints(price);

        Item item = new Item(productItem.getId());

        items.add(item);
        return item;
    }

    public Item getItem(Long itemId) {
        return items.stream().filter(i -> i.getId().equals(itemId)).findFirst().orElse(null);
    }

    public void applyEquippedItems(EquippedItems equippedItems) {
        Set<Long> equippedIds = equippedItems.getEquippedItems()
                .stream()
                .map(Item::getId)
                .collect(Collectors.toSet());

        for (Item owned : this.items) {
            owned.equip(equippedIds.contains(owned.getId()));
        }
    }

    public void rename(String name) {
        this.name = name;
    }
}