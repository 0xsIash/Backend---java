package com.services;

import com.model.Account;

public interface AccountService {
	boolean logIn(Account account);
	boolean signUp(Account account);
	
}
