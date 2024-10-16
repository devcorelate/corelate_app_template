package com.corelate.orchestrator.mapper;

import com.corelate.orchestrator.dto.AccountDto;
import com.corelate.orchestrator.entity.Accounts;

public class TemplateMapper {

    public static AccountDto mapToAccountsDto(Accounts account, AccountDto accountDto){
        accountDto.setAccountNumber(account.getAccountNumber());
        accountDto.setAccountType(account.getAccountType());
        accountDto.setBranchAddress(account.getBranchAddress());
        return accountDto;
    }

    public static Accounts mapToAccounts(AccountDto accountDto, Accounts accounts){
        accounts.setAccountNumber(accountDto.getAccountNumber());
        accounts.setAccountType(accountDto.getAccountType());
        accounts.setBranchAddress(accountDto.getBranchAddress());
        return accounts;
    }
}
