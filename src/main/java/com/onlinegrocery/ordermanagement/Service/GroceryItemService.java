package com.onlinegrocery.ordermanagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlinegrocery.ordermanagement.Entity.GroceryItem;
import com.onlinegrocery.ordermanagement.Repository.GroceryItemRepository;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository groceryItemRepository;
    
    public GroceryItem createGroceryItem(GroceryItem groceryItem){
        return groceryItemRepository.save(groceryItem);
    }

    public GroceryItem findGroceryItemById(Long id){
        return groceryItemRepository.findById(id).orElseThrow(()-> new RuntimeException("GroceryItem with id "+id +" not found"));
    }

    public List<GroceryItem> findAllGroceryItemByIds(List<Long> groceryItemIds){
        return groceryItemRepository.findAllById(groceryItemIds);
    }

    public GroceryItem updateGroceryItem(Long id, GroceryItem groceryItem){
        GroceryItem groceryItem2 = findGroceryItemById(id);
        groceryItem2.setCategory(groceryItem.getCategory());
        groceryItem2.setName(groceryItem.getName());
        groceryItem2.setPrice(groceryItem.getPrice());
        groceryItem2.setQuantity(groceryItem.getQuantity());
        return groceryItem2;
    }

    public void deleteGroceryItem(Long id){
        GroceryItem groceryItem = findGroceryItemById(id);
        groceryItemRepository.delete(groceryItem);
    }
}
