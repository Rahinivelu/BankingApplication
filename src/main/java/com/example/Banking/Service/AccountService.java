package com.example.Banking.Service;

import com.example.Banking.Dto.AccountDto;
import java.util.*;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    
    AccountDto getAccountById(Long id);
    
    AccountDto deposit(Long id,double amount);
    
    AccountDto withdraw(Long id, double amount) throws Exception;
    
    List<AccountDto> getAllAccounts();
    
    void deleteAccount(long id);
}
