package com.example.nyangtodac_domain.service;

import com.example.nyangtodac_domain.domain.cat.Cat;
import com.example.nyangtodac_domain.domain.cat.Item;
import com.example.nyangtodac_domain.domain.product.ProductItem;
import com.example.nyangtodac_domain.domain.user.User;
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

//    public void setItemEquipped(EquipItemRequest request, Long id, User user) {
//        Cat cat = getCatById(user.getId());
//
//        List<OwnedItem> ownedItems = cat.getItems();
//        OwnedItem ownedItem = ownedItems.stream()
//            .filter(oi -> oi.getId().equals(id))
//            .findFirst()
//            .orElseThrow(() -> new RuntimeException("아이템을 소유하고 있지 않습니다."));
//
//        if (request.getIsUsed()) {
//            cat.equip(ownedItem);
//        } else {
//            cat.unEquip(ownedItem);
//        }
//    }
//
//    public void registerItem(CreateItemRequest request) {
//        Item item = new Item(
//            request.getName(),
//            request.getPrice(),
//            request.getCategory(),
//            request.getImageUrl(),
//            request.getOffsetX(),
//            request.getOffsetY()
//        );
//        productRepository.save(item);
//    }

    private Cat getCatById(Long id) {
        return catRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("고양이를 찾는데 실패하였습니다."));
    }

    private ProductItem getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("아이템을 찾는데 실패하였습니다."));
    }
}
