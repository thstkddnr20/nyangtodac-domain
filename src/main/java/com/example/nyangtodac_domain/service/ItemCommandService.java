package com.example.nyangtodac_domain.service;

import com.example.nyangtodac_domain.domain.cat.Cat;
import com.example.nyangtodac_domain.domain.cat.EquippedItems;
import com.example.nyangtodac_domain.domain.cat.Item;
import com.example.nyangtodac_domain.domain.product.ProductItem;
import com.example.nyangtodac_domain.domain.user.User;
import com.example.nyangtodac_domain.dto.EquipItemRequest;
import com.example.nyangtodac_domain.repository.CatRepository;
import com.example.nyangtodac_domain.repository.ProductItemRepository;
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
        ProductItem product = getProductById(productId);
        cat.purchaseItem(product);
    }

    public void setItemEquipped(EquipItemRequest request, Long itemId, User user) {
        Cat cat = getCatById(user.getId());

        Item item = cat.getItem(itemId);
        if (item == null) {
            throw new RuntimeException("아이템을 소유하고 있지 않습니다.");
        }

        //착용하지 않은 아이템은?
        EquippedItems equippedItems = new EquippedItems(cat.getItems());
        if (request.getIsUsed()) {
            equippedItems.equip(item);
        } else {
            equippedItems.unEquip(item);
        }

        cat.applyEquippedItems(equippedItems);
    }

    private Cat getCatById(Long id) {
        return catRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("고양이를 찾는데 실패하였습니다."));
    }

    private ProductItem getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("아이템을 찾는데 실패하였습니다."));
    }
}
