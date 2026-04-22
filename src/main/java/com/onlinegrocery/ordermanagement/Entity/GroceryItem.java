package com.onlinegrocery.ordermanagement.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Table(name = "grocery_items")
@Entity
@Data
public class GroceryItem {

    @Id
    @GeneratedValue
    @Column(name = "groceryitem_id")
    private Long id;
    
    private String name;
    private String category;
    private double price;
    private Long quantity;
}
