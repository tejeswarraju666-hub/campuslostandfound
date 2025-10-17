package com.campuslostfound.controller;

import com.campuslostfound.dto.ItemDTO;
import com.campuslostfound.entity.Item;
import com.campuslostfound.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    
    @Autowired
    private ItemService itemService;
    
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }
    
    @GetMapping("/location")
    public List<Item> getItemsByLocation(@RequestParam String location) {
        return itemService.getItemsByLocation(location);
    }
    
    @PostMapping("/api")
    public Item createItem(@RequestBody ItemDTO itemDTO) {
        return itemService.createItem(itemDTO);
    }
    
    @PutMapping("/{id}/claim")
    public Item claimItem(@PathVariable Long id, @RequestParam Long userId) {
        return itemService.claimItem(id, userId);
    }
}