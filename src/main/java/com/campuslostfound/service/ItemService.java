package com.campuslostfound.service;

import com.campuslostfound.dto.ItemDTO;
import com.campuslostfound.entity.Category;
import com.campuslostfound.entity.Item;
import com.campuslostfound.entity.User;
import com.campuslostfound.exception.ResourceNotFoundException;
import com.campuslostfound.repository.CategoryRepository;
import com.campuslostfound.repository.ItemRepository;
import com.campuslostfound.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private EmailService emailService;
    
    public Item createItem(ItemDTO dto) {
        Item item = new Item();
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setStatus(dto.getStatus());
        item.setPhotoUrl(dto.getPhotoUrl());
        item.setLocation(dto.getLocation());
        
        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));
            
            if (dto.getStatus() == Item.ItemStatus.LOST) {
                item.setLostBy(user);
            } else if (dto.getStatus() == Item.ItemStatus.FOUND) {
                item.setFoundBy(user);
            }
        }
        
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            item.setCategory(category);
        }
        
        return itemRepository.save(item);
    }
    
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    
    public List<Item> getRecentItems(int limit) {
        return itemRepository.findTop5ByOrderByCreatedAtDesc();
    }
    
    public List<Item> getItemsByLocation(String location) {
        return itemRepository.findByLocation(location);
    }
    
    public Item claimItem(Long itemId, Long userId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        item.setStatus(Item.ItemStatus.CLAIMED);
        item.setFoundBy(user);
        
        // Send email notification to item owner
        if (item.getLostBy() != null) {
            emailService.sendItemFoundNotification(
                item.getLostBy().getEmail(),
                item.getTitle(),
                user.getName(),
                user.getEmail()
            );
        }
        
        return itemRepository.save(item);
    }
}