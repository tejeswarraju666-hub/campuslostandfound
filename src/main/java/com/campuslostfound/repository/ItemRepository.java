package com.campuslostfound.repository;

import com.campuslostfound.entity.Category;
import com.campuslostfound.entity.Item;
import com.campuslostfound.entity.Item.ItemStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    
    List<Item> findByStatus(ItemStatus status);
    
    List<Item> findByLocation(String location);
    
    List<Item> findByCategory(Category category);
    
    List<Item> findTop5ByOrderByCreatedAtDesc();
}