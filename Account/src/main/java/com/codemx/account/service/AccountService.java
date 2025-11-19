package com.codemx.account.service;

import com.codemx.account.dto.AccountsDto;
import com.codemx.account.dto.CustomerDto;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface AccountService {
    /**
     * @Param Cum
     * */
    public void createAccount(CustomerDto customerDto);
    public CustomerDto fecthAccountDetails(@RequestParam String mobile);
    boolean updateAccount(CustomerDto customerDto);
    boolean deleteAccount(String mobile);
    boolean updateCommunicationSw(Long accountNumber);
}
