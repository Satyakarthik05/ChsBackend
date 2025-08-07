package com.chs.rxhms.Gps.api;

import com.chs.rxhms.Gps.entity.Shop;
import com.chs.rxhms.Gps.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shops")
public class ShopController {

    @Autowired
    private ShopRepository shopRepository;

    @PostMapping
    public Shop createShop(@RequestBody Shop shop) {
        return shopRepository.save(shop);
    }

    @GetMapping
    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }

    @PutMapping("/{id}")
    public Shop updateShop(@PathVariable Long id, @RequestBody Shop updatedShop) {
        Shop shop = shopRepository.findById(id).orElseThrow();
        shop.setName(updatedShop.getName());
        shop.setLocation(updatedShop.getLocation());
        shop.setPincode(updatedShop.getPincode());
        shop.setCoordinatesJson(updatedShop.getCoordinatesJson());
        return shopRepository.save(shop);
    }
}
