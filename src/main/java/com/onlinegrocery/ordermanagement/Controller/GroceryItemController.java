package com.onlinegrocery.ordermanagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onlinegrocery.ordermanagement.Entity.GroceryItem;
import com.onlinegrocery.ordermanagement.Service.GroceryItemService;


@RequestMapping("/api/grocery-items")
@RestController
public class GroceryItemController {
    
    @Autowired
    private GroceryItemService groceryItemService;

    @PostMapping("/create")
    public ResponseEntity<GroceryItem> createResponseEntity(@RequestBody GroceryItem groceryItem){
        GroceryItem savedGroceryItem= groceryItemService.createGroceryItem(groceryItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedGroceryItem);
    }


    @GetMapping("/get/{groceryItemId}")
    public ResponseEntity<GroceryItem> getResponseEntity(@PathVariable Long groceryItemId){
        GroceryItem groceryItem = groceryItemService.findGroceryItemById(groceryItemId);
        return ResponseEntity.ok(groceryItem);
    }

    @PutMapping("/update/{groceryItemId}")
    public ResponseEntity<GroceryItem> updateGroceryItem(@PathVariable Long groceryItemId,@RequestBody GroceryItem groceryItem){
        GroceryItem updatedGroceryItem = groceryItemService.updateGroceryItem(groceryItemId, groceryItem);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatedGroceryItem);
    }

    @DeleteMapping("/delete/{groceryItemId}")
    public ResponseEntity<?> deleteGroceryItem(@PathVariable Long groceryItemId){
        groceryItemService.deleteGroceryItem(groceryItemId);
        return ResponseEntity.ok().body("GroceryItem with id : "+ groceryItemId+" has been deleted");
    }

}
