package com.onlinegrocery.ordermanagement.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onlinegrocery.ordermanagement.Entity.Customer;
import com.onlinegrocery.ordermanagement.Repository.CustomerRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Customer with id : "+ id+" not found"));
    }

    public Customer updateCustomer(Long id, Customer tempCustomer){
        Customer customer = customerRepository.getReferenceById(id);
        customer.setPhone(tempCustomer.getPhone());
        customer.setAddress(tempCustomer.getAddress());
        customer.setEmail(tempCustomer.getEmail());
        customer.setName(tempCustomer.getName());
        customerRepository.save(customer);
        return customer;
    }

    public void deleteCustomer(Long id){
        Customer customer = customerRepository.getReferenceById(id);
        customerRepository.delete(customer);
    }
}
