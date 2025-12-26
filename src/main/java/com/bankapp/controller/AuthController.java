package com.bankapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.bankapp.service.UserService;
import com.bankapp.entity.UserAccount;

@Controller
public class AuthController {

	private final UserService service;

	public AuthController(UserService s) {
		this.service = s;
	}

	
	
	  
	  @GetMapping("/") public String home(){return "login";}
	

	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password, Model model) {

		UserAccount user = service.login(username, password);

		model.addAttribute("accountNo", user.getAccountNumber());
		model.addAttribute("balance", user.getBalance());

		return "dashboard";
	}

	@GetMapping("/register")
	public String reg() {
		return "register";
	}

	@PostMapping("/register")
	public String register(@RequestParam String username, @RequestParam String password, Model model) {

		UserAccount user = service.registerUser(username, password);

		model.addAttribute("accountNo", user.getAccountNumber());
		model.addAttribute("balance", user.getBalance());

		return "login";
	}

	@GetMapping("/logout")
	public String logout() {
		return "login";
	}
}
