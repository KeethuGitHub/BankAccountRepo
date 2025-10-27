package com.example.demo.service;

import com.example.demo.entity.AccountEntity;

public interface AccountServiceInterface {
	public int deposit(String accountNumber, int amount);
	public int withdraw(String accountNumber,int amount);
	public boolean checkAccount(String accountNumber);
	public void createAccount(AccountEntity accountEntity);
}
