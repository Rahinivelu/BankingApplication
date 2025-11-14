package com.example.Banking.Service;

import com.example.Banking.Dto.AccountDto;
import com.example.Banking.Enity.Account;
import com.example.Banking.Mapper.AccountMapper;
import com.example.Banking.Repository.AccountRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;


@Service
public class AccountserviceImpl implements AccountService{
    
    @Autowired
    private AccountRespository accountRespository;
    
    
    public void AcccountserviceImpl(AccountRespository accountRepository){
        this.accountRespository=accountRespository;
    }
    
    @Override
    public AccountDto createAccount (AccountDto accountDto) {
        Account account= AccountMapper.maptoAccount (accountDto);
        Account saveAccount=accountRespository.save (account);
        return AccountMapper.mapToAccountDto (saveAccount);
    }
    
    @Override
    public AccountDto getAccountById (Long id) {
        Account acc=accountRespository
                .findById (id).orElseThrow (() -> new RuntimeException ("Account doesn't exist"));
        return AccountMapper.mapToAccountDto (acc);
    }
    
    @Override
    public AccountDto deposit (Long id, double amount) {
        Account acc=accountRespository
                .findById (id).orElseThrow (() -> new RuntimeException ("Account doesn't exist"));
        double balance=acc.getBalance ()+amount;
        acc.setBalance (balance);
        Account savedAccount=accountRespository.save (acc);
        return AccountMapper.mapToAccountDto (savedAccount);
    }
    
    @Override
    public AccountDto withdraw (Long id, double amount) throws Exception {
        
        Account acc = accountRespository
                .findById (id).orElseThrow (() -> new RuntimeException ("Account doesn't exist"));
        
        Double value = acc.getBalance ();
        
        Account savedAccount;
        if (value < amount) {
            throw new Exception ("Insufficient balance");
        } else {
            Double total = value - amount;
            acc.setBalance (total);
            savedAccount = accountRespository.save (acc);
            
        }
        return AccountMapper.mapToAccountDto (savedAccount);
    }
    
    @Override
    public List<AccountDto> getAllAccounts () {
        
        List<Account> account=accountRespository.findAll ();
        return  account.stream ().map ((accounts) ->AccountMapper.mapToAccountDto (accounts)).collect (Collectors.toList ());
    }
    
    @Override
    public void deleteAccount (long id) {
       Account account=accountRespository.findById (id).orElseThrow (()->new RuntimeException ("Account doesn't exist"));
       
       accountRespository.deleteById (account.getId ());
       
    }
    
    
}
