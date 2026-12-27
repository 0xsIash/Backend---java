package com.services;

import java.sql.SQLException;

import com.model.Account;

public interface AccountService {
	Account logIn(String userNameOrEmail, String password);
	boolean signUp(Account account);
	String createRememberToken(Long accountId);
	void clearRememberToken(Long id);
	boolean validateRememberToken(Long accountId, String token) throws SQLException;
	Account getAccountById(Long accountId);
}
