package com.services.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

import javax.sql.DataSource;

import org.mindrot.jbcrypt.BCrypt;

import com.model.Account;
import com.services.AccountService;

public class AccountServiceImpl implements AccountService{
	private DataSource dataSource;
	
	public AccountServiceImpl(DataSource dataSource) throws SQLException {
		if(Objects.isNull(dataSource)) {
			throw new SQLException("Data source must be not null");
		}
		this.dataSource = dataSource;
	}

	private boolean verifyPassword(String password, String passwordHash) {
		return BCrypt.checkpw(password, passwordHash);
	}
	
	@Override
	public Account logIn(String userNameOrEmail, String password) {
		String query = "SELECT * FROM HR.ACCOUNT WHERE EMAIL = ? OR USERNAME = ?";
		try(Connection connection = dataSource.getConnection();
				PreparedStatement statement = connection.prepareStatement(query)){
			
			statement.setString(1, userNameOrEmail);
			statement.setString(2, userNameOrEmail);
			
			try(ResultSet resultSet = statement.executeQuery()){
				if(resultSet.next()) {
					String hashedPassword = resultSet.getString("PASSWORDHASH");
					if(verifyPassword(password,hashedPassword)) {
						String userName = resultSet.getString("USERNAME");
						String email = resultSet.getString("EMAIL");
						Long id = resultSet.getLong("USERID");
						return new Account(id,userName,email,hashedPassword);
					}
					
				}
			}
			
		}catch (SQLException e) {
			throw new RuntimeException("Database  error during login.", e);
	    }
		
		return null;
	}
	
	private String hashPassword(String password) {
		String salt = BCrypt.gensalt();
		// Hash the password
        return BCrypt.hashpw(password, salt);
	}
	
	@Override
	public boolean signUp(Account account) {
		String hashedPassword = hashPassword(account.getpassword());
		
        // add to database
        String query = "INSERT INTO HR.ACCOUNT (USERNAME, EMAIL, PASSWORDHASH) VALUES (?,?,?)";
        try(Connection connection = dataSource.getConnection();
        	PreparedStatement statement = connection.prepareStatement(query)){
        	statement.setString(1, account.getUserName());
        	statement.setString(2, account.getEmail());
        	statement.setString(3, hashedPassword);
        	
        	return statement.executeUpdate() > 0;
        	
        }catch(SQLException e) {

		    if (e.getErrorCode() == 1) {
		        throw new RuntimeException("Account already exists.");
		    }

		    throw new RuntimeException("Database error: " + e.getMessage());
		}
	}



}
