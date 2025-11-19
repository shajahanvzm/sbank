package com.codemx.account.service.impl;

import com.codemx.account.dto.AccountMessageDto;
import com.codemx.account.dto.AccountsDto;
import com.codemx.account.dto.CustomerDto;
import com.codemx.account.entity.Accounts;
import com.codemx.account.entity.Customer;
import com.codemx.account.exception.CustomerAlreadyExistsException;
import com.codemx.account.exception.ResourceNotFoundException;
import com.codemx.account.mapper.AccountsMapper;
import com.codemx.account.mapper.CustomerMapper;
import com.codemx.account.repository.AccountsRepository;
import com.codemx.account.repository.CustomerRepository;
import com.codemx.account.service.AccountService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.LoaderOptions;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
@Slf4j
public class AccountsServiceImpl implements AccountService {

    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;
    private final StreamBridge streamBridge;


    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer>   optionalCustomer = customerRepository.findByMobile(customer.getMobile());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer already exists with mobile: " + customer.getMobile());
        }
//        customer.setCreatedAt(LocalDateTime.now());
//        customer.setCreatedBy("Anonymous");
        Customer customerDb =  customerRepository.save(customer);
        Accounts accountDb = accountsRepository.save(createAccount(customerDb));
        sendCommunication(accountDb, customerDb);
        sendCommunication(accountDb, customerDb);
    }
    private void sendCommunication(Accounts account, Customer  customer){
        var accountMessageDto   = new AccountMessageDto(account.getAccountNumber(), customer.getName(), customer.getEmail(), customer.getMobile());
        log.info("Sending account message to customer " + accountMessageDto);
        var result = streamBridge.send("sendCommunication-out-0", accountMessageDto);
        log.info("Is the communication request successfully processed? : {} ",result);
    }

    @Override
    public CustomerDto fecthAccountDetails(String mobile) {
       Customer customer =  customerRepository.findByMobile(mobile).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "Mobile", mobile)
        );

        Accounts accounts =  accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account", "Custmer Id ", customer.getCustomerId().toString())
        );
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        AccountsDto accountsDto = AccountsMapper.mapToAccountsDto(accounts, new AccountsDto());
        customerDto.setAccountsDto(accountsDto);
        return customerDto;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if(accountsDto != null){
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber())
                    .orElseThrow(()-> new ResourceNotFoundException("Account", "AccountNumber", accountsDto.getAccountNumber().toString()));
            AccountsMapper.mapToAccounts(accountsDto, accounts);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(()-> new ResourceNotFoundException("Customer", "Id", customerId.toString()));
            CustomerMapper.mapToCustomer(customerDto, customer);
            customerRepository.save(customer);
            isUpdated = true;

        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobile) {
        Customer customer = customerRepository.findByMobile(mobile).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "Mobile", mobile)
        );
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }

    @Override
    public boolean updateCommunicationSw(Long accountNumber) {
        boolean isUpdated = false;
        if(accountNumber != null){
            Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber",accountNumber.toString())
            );
            accounts.setCommunicationSw(true);
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return isUpdated;
    }

    private Accounts createAccount(Customer customer) {
        Accounts newAccounts = new Accounts();
        newAccounts.setCustomerId(customer.getCustomerId());
        long randomAccountNumber = 10000000000L + new Random().nextInt(900000000);
        newAccounts.setAccountNumber(randomAccountNumber);
        newAccounts.setAccountType("Savings");
        newAccounts.setBranchAddress("Thevara");
//        newAccounts.setCreatedAt(LocalDateTime.now());
//        newAccounts.setCreatedBy("Anonymous");
        return  newAccounts;

    }
}
