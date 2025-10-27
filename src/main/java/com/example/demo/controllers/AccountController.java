package com.example.demo.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.AccountEntity;
import com.example.demo.service.AccountService;
import com.example.demo.service.AccountServiceInterface;


@RestController
@RequestMapping("/test")
public class AccountController {

	@Autowired
	private AccountServiceInterface accountServiceint;
	
	@PostMapping("/addAccount")
	public String createAccount(@RequestBody AccountEntity accountEntity) {
		accountServiceint.createAccount(accountEntity);
		return "added";
	}

	
	@GetMapping("/account/deposit")
	public int depositAmount()
	{
		int amountTobeDeposited = 1000;
		String accountNumber = "qwe123";
		if(accountServiceint.checkAccount(accountNumber)) {
			int balanceAmount = accountServiceint.deposit(accountNumber,amountTobeDeposited);
			return balanceAmount;
		}
		return 0;
		
	}
	
	@RequestMapping("/account/withdraw")
	public int withdrawAmount() {
		int withdrawAmount = 500;
		//int balaceAfterWithdraw = accountService.withdraw();
		//return balaceAfterWithdraw;
		return 0;
	}
}
