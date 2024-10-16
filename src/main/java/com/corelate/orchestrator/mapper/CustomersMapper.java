package com.corelate.accounts.mapper;

import com.corelate.accounts.dto.CustomerDto;
import com.corelate.accounts.entity.Customer;


public class CustomersMapper {

    public static CustomerDto mapToCustomersDto(Customer customer, CustomerDto customerDto){
        customerDto.setEmail(customer.getEmail());
        customerDto.setFirst_name(customer.getFirst_name());
        customerDto.setLast_name(customer.getLast_name());
        customerDto.setMiddle_name(customer.getMiddle_name());
        customerDto.setPassword(customer.getPassword());
        customerDto.setMobileNumber(customer.getMobileNumber());
        return customerDto;
    }

    public static Customer mapToCustomers(CustomerDto customerDto, Customer customer){
        customer.setEmail(customerDto.getEmail());
        customer.setFirst_name(customerDto.getFirst_name());
        customer.setLast_name(customerDto.getLast_name());
        customer.setMiddle_name(customerDto.getMiddle_name());
        customer.setPassword(customerDto.getPassword());
        customer.setMobileNumber(customerDto.getMobileNumber());
        return customer;
    }
}
