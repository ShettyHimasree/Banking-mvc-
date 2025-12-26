package com.bankapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.bankapp.service.UserService;

@Controller
@RequestMapping("/bank")
public class BankController {

    private final UserService service;
    public BankController(UserService s){this.service=s;}

    @PostMapping("/deposit")
    public String dep(@RequestParam Long accountNo,
                      @RequestParam double amount,
                      Model m) {

        m.addAttribute("balance", service.deposit(accountNo, amount));
        m.addAttribute("accountNo", accountNo);
        return "dashboard";
    }

    @PostMapping("/withdraw")
    public String wit(@RequestParam Long accountNo,
                      @RequestParam double amount,
                      Model m) {

        m.addAttribute("balance", service.withdraw(accountNo, amount));
        m.addAttribute("accountNo", accountNo);
        return "dashboard";
    }
    @GetMapping("/balance")
    public String bal(@RequestParam Long accountNo, Model m) {

        m.addAttribute("accountNo", accountNo);
        m.addAttribute("balance", service.checkBalance(accountNo));
        

        return "dashboard";
    }

	
}
