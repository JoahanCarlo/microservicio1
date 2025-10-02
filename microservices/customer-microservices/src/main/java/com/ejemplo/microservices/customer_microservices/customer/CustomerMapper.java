package com.ejemplo.microservices.customer_microservices.customer;

import org.springframework.stereotype.Service;

@Service
public class CustomerMapper {
    public Customer toCustomer(CustomerRequest customerRequest){
        return Customer.builder()
                .id(customerRequest.id())
                .firstName(customerRequest.firstName())
                .lastName(customerRequest.lastName())
                .email(customerRequest.email())
                .phone(customerRequest.phoneNumber())
                .address(customerRequest.address())
                .city(customerRequest.city())
                .build();
    }
}
