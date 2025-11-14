package com.example.Banking.Enity;


import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@Table(name="Accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String accountHolderName;
    private Double balance;
    
    public Account (long id, String accountHolderName, Double balance) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
    public Account () {
    }
    
    public long getId () {
        return id;
    }
    
    public void setId (long id) {
        this.id = id;
    }
    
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
    
    @Override
    public boolean equals (Object o) {
        if (o == null || getClass () != o.getClass ()) return false;
        Account account = (Account) o;
        return id == account.id && Objects.equals (accountHolderName, account.accountHolderName) && Objects.equals (balance, account.balance);
    }
    
    @Override
    public int hashCode () {
        return Objects.hash (id, accountHolderName, balance);
    }
    
    @Override
    public String toString () {
        return "Account{" +
                "id=" + id +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
