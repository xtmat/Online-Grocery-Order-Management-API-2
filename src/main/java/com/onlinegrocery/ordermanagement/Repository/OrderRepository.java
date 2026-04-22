package com.onlinegrocery.ordermanagement.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.onlinegrocery.ordermanagement.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
    
}
