package com.example.nyangtodac_domain.cat.service;

import com.example.nyangtodac_domain.cat.domain.Cat;
import com.example.nyangtodac_domain.cat.infrastructure.jpa.CatEntity;
import com.example.nyangtodac_domain.cat.domain.EquippedItems;
import com.example.nyangtodac_domain.cat.infrastructure.jpa.ItemEntity;
import com.example.nyangtodac_domain.product.infrastructure.jpa.ProductItemEntity;
import com.example.nyangtodac_domain.user.domain.User;
import com.example.nyangtodac_domain.user.infrastructure.jpa.UserEntity;
import com.example.nyangtodac_domain.cat.controller.dto.EquipItemRequest;
import com.example.nyangtodac_domain.cat.infrastructure.CatRepository;
import com.example.nyangtodac_domain.product.infrastructure.ProductItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ItemCommandService {

    private final ProductItemRepository productRepository;
    private final CatRepository catRepository;

    public void purchaseItem(Long productId, User user) {
        Cat cat = getCatById(user.getId());
        ProductItemEntity product = getProductById(productId);
        cat.purchaseItem(product);
    }

    public void setItemEquipped(EquipItemRequest request, Long itemId, UserEntity userEntity) {
        CatEntity catEntity = getCatById(userEntity.getId());

        ItemEntity itemEntity = catEntity.getItem(itemId);
        if (itemEntity == null) {
            throw new RuntimeException("아이템을 소유하고 있지 않습니다.");
        }

        //착용하지 않은 아이템은?
        EquippedItems equippedItems = new EquippedItems
                (catEntity.getItemEntities());
        if (request.getIsUsed()) {
            equippedItems.equip(itemEntity);
        } else {
            equippedItems.unEquip(itemEntity);
        }

        catEntity.applyEquippedItems(equippedItems);
    }

    private Cat getCatById(Long id) {
        return catRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("고양이를 찾는데 실패하였습니다.")).toDomain();
    }

    private ProductItemEntity getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("아이템을 찾는데 실패하였습니다."));
    }
}
