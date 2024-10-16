package com.corelate.accounts.service.impl;

import com.corelate.accounts.constants.AccountsConstants;
import com.corelate.accounts.dto.AccountDto;
import com.corelate.accounts.dto.CustomerDto;
import com.corelate.accounts.dto.AccountsMsgDto;
import com.corelate.accounts.dto.LoginRequestDto;
import com.corelate.accounts.entity.Accounts;
import com.corelate.accounts.entity.Customer;
import com.corelate.accounts.exeption.CustomerAlreadyExistsException;
import com.corelate.accounts.exeption.ResourceNotFoundException;
import com.corelate.accounts.mapper.AccountsMapper;
import com.corelate.accounts.mapper.CustomersMapper;
import com.corelate.accounts.repository.AccountsRepository;
import com.corelate.accounts.repository.CustomersRepository;
import com.corelate.accounts.service.IAccountsService;
import com.corelate.accounts.utility.JwtUtil;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private static final Logger log = LoggerFactory.getLogger(AccountsServiceImpl.class);

    private AccountsRepository accountsRepository;
    private CustomersRepository customersRepository;
    private final StreamBridge streamBridge;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomersMapper.mapToCustomers(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customersRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException(customerDto.getMobileNumber()
                    + " mobile number is already registered");
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Admin");
        Customer saveCustomer = customersRepository.save(customer);
        Accounts savedAccount = accountsRepository.save(createNewAccount(saveCustomer));
        sendCommunication(savedAccount, saveCustomer);
    }

    private void sendCommunication(Accounts account, Customer customer) {
        var accountsMsgDto = new AccountsMsgDto(account.getAccountNumber(), customer.getFirst_name(),
                customer.getEmail(), customer.getMobileNumber());
        log.info("Sending Communication request for the details: {}", accountsMsgDto);
        var result = streamBridge.send("sendCommunication-out-0", accountsMsgDto);
        log.info("Is the Communication request successfully triggered ? : {}", result);
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer = customersRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );

        Accounts account = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString())
        );

        CustomerDto customerDto = CustomersMapper.mapToCustomersDto(customer, new CustomerDto());
        customerDto.setAccountDto(AccountsMapper.mapToAccountsDto(account, new AccountDto()));


        return customerDto;
    }

    public List<CustomerDto> fetchAllAccount() {
        List<CustomerDto> customerDtos = new ArrayList<>();
        List<Customer> customers = customersRepository.findAll();
        for (Customer customer : customers) {
            Accounts account = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                    ()-> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString())
            );

            CustomerDto customerDto = CustomersMapper.mapToCustomersDto(customer, new CustomerDto());
            customerDto.setAccountDto(AccountsMapper.mapToAccountsDto(account, new AccountDto()));
            customerDtos.add(customerDto);
        }
        return customerDtos;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountDto accountDto = customerDto.getAccountDto();
        if(accountDto != null){
            Accounts accounts = accountsRepository.findById(accountDto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountDto.getAccountNumber().toString())
            );
            AccountsMapper.mapToAccounts(accountDto, accounts);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomerId();
            Customer customer = customersRepository.findById(customerId).orElseThrow(
                    ()->new ResourceNotFoundException("Customer", "CustomerID", customerId.toString())
            );
            CustomersMapper.mapToCustomers(customerDto,customer);
            customersRepository.save(customer);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customersRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );

        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customersRepository.deleteById(customer.getCustomerId());
        return true;
    }


    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType("Admin");
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Admin");
        return newAccount;
    }

    /**
     * @param accountNumber - Long
     * @return boolean indicating if the update of communication status is successful or not
     */
    @Override
    public boolean updateCommunicationStatus(Long accountNumber) {
        boolean isUpdated = false;
        if(accountNumber !=null ){
            Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber", accountNumber.toString())
            );
            accounts.setCommunicationSw(true);
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return  isUpdated;
    }

    /**
     * @param loginRequest
     * @return String for token
     */
    @Override
    public LoginDto loginAccount(LoginRequestDto loginRequest) {
        boolean isLogin = false;

        Customer customer = customersRepository.findByEmail(loginRequest.getEmail()).orElseThrow(
                ()-> new ResourceNotFoundException("Customer", "email", loginRequest.getEmail())
        );

        if (customer != null && customer.getPassword().equals(loginRequest.getPassword())) {
            // Generate JWT Token
            String token = jwtUtil.generateToken(customer.getEmail());
            return token;
        } else {
            throw new RuntimeException("Invalid credentials");
        }

    }


    public List<Accounts> getAllAccoutns() {
        List<Accounts> accounts = new ArrayList<>();

        return accounts;
    }


}
