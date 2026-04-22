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

import com.onlinegrocery.ordermanagement.Entity.Customer;
import com.onlinegrocery.ordermanagement.Service.CustomerService;

@RequestMapping("/api/customers")
@RestController
public class CustomerController {

    // @Autowired
    // private CustomerRepository customerRepository;
    @Autowired
    private CustomerService customerService;
    
    @PostMapping("/create")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer){
        Customer savedCustomer = customerService.createCustomer(customer);
        return ResponseEntity.ok(savedCustomer);
    }


    @GetMapping("/get/{customerId}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long customerId){
        Customer retrievedCustomer = customerService.getCustomerById(customerId);
        return ResponseEntity.status(HttpStatus.OK).body(retrievedCustomer);
    }

    @PutMapping("/update/{customerId}")
    public ResponseEntity<Customer> updateCustomerPhone(@PathVariable Long customerId, @RequestBody Customer customer){
        Customer updatedCustomer = customerService.updateCustomer(customerId, customer);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatedCustomer);
    }

    @DeleteMapping("/delete/{customerId}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long customerId){
        customerService.deleteCustomer(customerId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
