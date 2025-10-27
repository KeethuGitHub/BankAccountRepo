package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AccountEntity;
import com.example.demo.repo.AccountRepo;

@Service
public class AccountService implements AccountServiceInterface{
	
	@Autowired
	private AccountRepo accountRepo;


	public boolean checkAccount(String accountNumber) {
		return accountRepo.findById(accountNumber).isPresent();
	}
	@Override
	public int deposit(String accountNumber, int amount) {
		AccountEntity account = accountRepo.findById(accountNumber).orElseThrow();
        int balance = account.getBalance() + amount;
        account.setBalance(balance);
        accountRepo.save(account);
        return balance;
	}

	@Override
	public int withdraw(String accountNumber, int amount) {
		// TODO Auto-generated method stub
		AccountEntity account = accountRepo.findById(accountNumber).orElseThrow();
        int balance = account.getBalance() - amount;
        account.setBalance(balance);
        accountRepo.save(account);
		return balance;
	}
	
	
	public void createAccount(AccountEntity account) {
		accountRepo.save(account);
	}

	

}
