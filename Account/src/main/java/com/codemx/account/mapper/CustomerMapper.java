package com.codemx.account.mapper;

import com.codemx.account.dto.AccountsDto;
import com.codemx.account.dto.CustomerDetailsDto;
import com.codemx.account.dto.CustomerDto;
import com.codemx.account.entity.Accounts;
import com.codemx.account.entity.Customer;

public class CustomerMapper {
    public static CustomerDto mapToCustomerDto(Customer customer, CustomerDto customerDto) {
        customerDto.setName(customer.getName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setMobile(customer.getMobile());
        return  customerDto;
    }

    public static Customer mapToCustomer(CustomerDto customerDto, Customer  customer) {
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobile(customerDto.getMobile());
        return  customer;
    }

    public static CustomerDetailsDto mapToCustomerDetailsDto(Customer customer, CustomerDetailsDto customerDetailsDto) {
        customerDetailsDto.setName(customer.getName());
        customerDetailsDto.setEmail(customer.getEmail());
        customerDetailsDto.setMobileNumber(customer.getMobile());
        return customerDetailsDto;
    }
}
