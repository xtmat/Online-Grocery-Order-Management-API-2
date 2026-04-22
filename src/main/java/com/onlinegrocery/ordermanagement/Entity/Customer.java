package com.onlinegrocery.ordermanagement.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;



@Entity
@Table(name = "customers")
@Data
public class Customer {
    
    @Column(name = "customer_id")
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    private String address;
    private Long phone;
}
