package com.example.Banking.Controller;


import com.example.Banking.Dto.AccountDto;
import com.example.Banking.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/banking")
public class AccountController {
    
    private AccountService accountService;
    
    
    @Autowired
    public void AccountController(AccountService accountService){
        this.accountService=accountService;
    }
    
    @PostMapping("/savedetail")
    public AccountDto addAccount(@RequestBody AccountDto accountDto){
        return accountService.createAccount (accountDto);
    }
    
    @GetMapping("/{id}")
    public AccountDto getAccountById(@PathVariable Long id){
         AccountDto accountDto=accountService.getAccountById (id);
         return accountDto;
    }
    
    @PutMapping("{id}/deposit")
    public AccountDto deposit(@PathVariable long id,@RequestBody Map<String,Double> request){
     Double value=request.get ("amount");
     AccountDto dto=accountService.deposit (id,value);
     return dto;
    }
    
    @PutMapping("{id}/withdraw")
    public AccountDto withdraw(@PathVariable long id,@RequestBody Map<String,Double> request) throws Exception {
        Double value=request.get ("amount");
        AccountDto dto=accountService.withdraw (id,value);
        return dto;
    }
    
    @GetMapping
    public List<AccountDto>  getAllAccounts(){
        List<AccountDto> dto=accountService.getAllAccounts ();
        return dto;
    }
    
    @DeleteMapping("{id}/delete")
    public String delete(@PathVariable long id){
    accountService.deleteAccount (id);
    return "The Account is Deleted Successfull!";
    }
}
