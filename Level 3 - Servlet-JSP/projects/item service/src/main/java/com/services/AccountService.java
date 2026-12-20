package com.services;

import com.model.Account;

public interface AccountService {
	Account logIn(String userNameOrEmail, String password);
	boolean signUp(Account account);
	
}
