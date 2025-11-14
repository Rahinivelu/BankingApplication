package com.example.Banking.Dto;

import lombok.*;

import java.util.Objects;


public class AccountDto {
    
    private long id;
    private String accountHolderName;
    private Double balance;
    
    public String getAccountHolderName () {
        return accountHolderName;
    }
    
    public void setAccountHolderName (String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public Double getBalance () {
        return balance;
    }
    
    public void setBalance (Double balance) {
        this.balance = balance;
    }
    
    public long getId () {
        return id;
    }
    
    public void setId (long id) {
        this.id = id;
    }
    
    public AccountDto (long id, String accountHolderName, Double balance) {
        this.id = id;
       this. accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
   
    @Override
    public boolean equals (Object o) {
        if (o == null || getClass () != o.getClass ()) return false;
        AccountDto that = (AccountDto) o;
        return Double.compare (balance, that.balance) == 0 && Objects.equals (id, that.id) && Objects.equals (accountHolderName, that.accountHolderName);
    }
    
    @Override
    public int hashCode () {
        return Objects.hash (id, accountHolderName, balance);
    }
    
    @Override
    public String toString () {
        return "AccountDto{" +
                "id=" + id +
                ", AccountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
