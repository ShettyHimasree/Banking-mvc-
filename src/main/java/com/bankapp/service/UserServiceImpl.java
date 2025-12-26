package com.bankapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.bankapp.repository.UserRepository;
import com.bankapp.entity.UserAccount;
import com.bankapp.exception.*;

import java.util.Random;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

   
    private Long generateAccountNumber() {
        return 1000000000L + new Random().nextInt(900000000);
    }

    @Override
    public UserAccount registerUser(String username, String password) {

       
        if (repo.existsByUsername(username)) {
        	throw new UsernameAlreadyExistsException("Username already exists");

        }

        UserAccount user = new UserAccount();
        user.setUsername(username);
        user.setPassword(password);

       
        Long accNo;
        do {
            accNo = generateAccountNumber();
        } while (repo.existsByAccountNumber(accNo));

        user.setAccountNumber(accNo);
        user.setBalance(0.0);

        return repo.save(user);
    }

    @Override
    public UserAccount login(String username, String password) {
        UserAccount user = repo.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("Invalid Username!! Please register"));

        if (!user.getPassword().equals(password)) {
            throw new UserNotFoundException("Invalid Password! Check your Password and try again");
        }
        return user;
    }

    @Override
    public double deposit(Long accountNo, double amount) {
        UserAccount user = repo.findByAccountNumber(accountNo)
                .orElseThrow(() -> new UserNotFoundException("Account not found"));
        if (user.getBalance() < 0) {
            throw new InsufficientBalanceException("Cannot deposit negative amount!");
        }
        user.setBalance(user.getBalance() + amount);
        repo.save(user);

        return user.getBalance();
    }

    @Override
    public double withdraw(Long accountNo, double amount) {
        UserAccount user = repo.findByAccountNumber(accountNo)
                .orElseThrow(() -> new UserNotFoundException("Account not found"));

        if (user.getBalance() < amount) {
            throw new InsufficientBalanceException("Not enough balance!");
        }

        user.setBalance(user.getBalance() - amount);
        repo.save(user);

        return user.getBalance();
    }

    @Override
    public double checkBalance(Long accountNo) {
        UserAccount user = repo.findByAccountNumber(accountNo)
                .orElseThrow(() -> new UserNotFoundException("Account not found"));

        return user.getBalance();
    }
}
