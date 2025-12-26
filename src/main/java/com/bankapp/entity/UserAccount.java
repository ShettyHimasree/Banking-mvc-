package com.bankapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_account")
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private Long accountNumber;

    private Double balance = 0.0;

    public UserAccount(){}

    public Long getId(){ return id; }

    public String getUsername(){ return username; }
    public void setUsername(String u){ this.username = u; }

    public String getPassword(){ return password; }
    public void setPassword(String p){ this.password = p; }

    public Long getAccountNumber(){ return accountNumber; }
    public void setAccountNumber(Long a){ this.accountNumber = a; }

    public Double getBalance(){ return balance; }
    public void setBalance(Double b){ this.balance = b; }
}
