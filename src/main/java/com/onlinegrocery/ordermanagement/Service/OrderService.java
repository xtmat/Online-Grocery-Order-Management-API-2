package com.onlinegrocery.ordermanagement.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.onlinegrocery.ordermanagement.Dto.OrderRequest;
import com.onlinegrocery.ordermanagement.Entity.Customer;
import com.onlinegrocery.ordermanagement.Entity.GroceryItem;
import com.onlinegrocery.ordermanagement.Entity.Order;
import com.onlinegrocery.ordermanagement.Repository.OrderRepository;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    @Autowired 
    private CustomerService customerService;
    @Autowired
    private GroceryItemService groceryItemService;



    public Order createOrder(OrderRequest orderRequest){
        Customer customer = customerService.getCustomerById(orderRequest.getCustomerId());
        List<GroceryItem> groceryItems = groceryItemService.findAllGroceryItemByIds(orderRequest.getGroceryItemIds());

        Double totalPrice = groceryItems.stream().mapToDouble((gi)->gi.getPrice()).sum();
        Order order = new Order();
        order.setCustomer(customer);
        order.setGroceryItems(groceryItems);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(totalPrice);
        orderRepository.save(order);
        return order;
    }


    public Order getOrderById(Long orderId){
        return orderRepository.findById(orderId).orElseThrow(()->new RuntimeException("Order with id : "+orderId+" not found"));
    }
}
