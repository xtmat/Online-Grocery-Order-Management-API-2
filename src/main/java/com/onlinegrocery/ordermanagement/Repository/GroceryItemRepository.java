package com.onlinegrocery.ordermanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.onlinegrocery.ordermanagement.Entity.GroceryItem;

public interface GroceryItemRepository extends JpaRepository<GroceryItem,Long> {
    
}
