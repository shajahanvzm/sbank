package com.codemx.account.service;

import com.codemx.account.dto.CustomerDetailsDto;

public interface CustomerService {
    /**
     * @param mobileNumber - Input Mobile Number
     * @return Customer Details based on a given mobileNumber
     */
    CustomerDetailsDto fetchCustomerDetails(String mobileNumber);
}
