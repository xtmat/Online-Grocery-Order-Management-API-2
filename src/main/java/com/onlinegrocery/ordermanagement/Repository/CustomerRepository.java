package com.onlinegrocery.ordermanagement.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.onlinegrocery.ordermanagement.Entity.Customer;;;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
    
}
