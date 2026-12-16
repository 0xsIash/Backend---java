package com.services;

import com.model.Account;

public interface AccountService {
	void logIn(Account account);
	void signUp(Account account);
}
