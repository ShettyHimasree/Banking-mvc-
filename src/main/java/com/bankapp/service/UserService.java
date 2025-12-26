package com.bankapp.service;

import com.bankapp.entity.UserAccount;

public interface UserService {
    UserAccount registerUser(String username,String password);
    UserAccount login(String username,String password);
    double deposit(Long acc,double amt);
    double withdraw(Long acc,double amt);
    double checkBalance(Long acc);
}
