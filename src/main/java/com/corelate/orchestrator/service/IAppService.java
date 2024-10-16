package com.corelate.accounts.service;

import com.corelate.accounts.dto.CustomerDto;
import com.corelate.accounts.dto.LoginRequestDto;

import java.util.List;

public interface IAccountsService {

    /**
     *     @param customerDto - CustomerDto Object
     *     @return boolean indicating if the update of Account detail is successful or not
     */
    void createAccount(CustomerDto customerDto);

    /**
     *     @param mobileNumber - Input Mobile Number
     *     @return Customer Details
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     *
     *     @return List of CustomerDtos Details
     */
    List<CustomerDto> fetchAllAccount();

    /**
     *     @param customerDto - CustomerDto Object
     *     @return boolean indicating if the update of Account detail is successful or not
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     *     @param mobileNumber - CustomerDto Object
     *     @return boolean indicating if the update of Account detail is successful or not
     */
    boolean deleteAccount(String mobileNumber);

    /**
     *
     * @param accountNumber - Long
     * @return boolean indicating if the update of communication status is successful or not
     */
    boolean updateCommunicationStatus(Long accountNumber);


    /**
     *     @param LoginRequestDto - loginRequestDto Object
     *     @return boolean indicating if the update of Account detail is successful or not
     */
    SessionResponseDto loginAccount(LoginRequestDto loginRequestDto);
}
