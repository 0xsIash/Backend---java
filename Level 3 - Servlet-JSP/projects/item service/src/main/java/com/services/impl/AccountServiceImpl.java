package com.services.impl;

import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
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
	
	private String generateRememberToken() {
		byte[] randomBytes = new byte[32];
		new SecureRandom().nextBytes(randomBytes);
		
		return Base64.getUrlEncoder()
	            .withoutPadding()
	            .encodeToString(randomBytes);
	}
	
	private String hashToken(String token) {
		return BCrypt.hashpw(token, BCrypt.gensalt());
	}
	
	@Override
	public String createRememberToken(Long accountId) {
		String token = generateRememberToken();
		String hashedToken = hashToken(token);
		Timestamp expiry = Timestamp.from(Instant.now().plus(30, ChronoUnit.DAYS));
		
		// update in database
		String query = "UPDATE HR.ACCOUNT SET REMEMBER_TOKEN_HASH = ?, TOKEN_EXPIRY = ? WHERE USERID = ?";
		try(Connection connection = dataSource.getConnection();
			PreparedStatement statement = connection.prepareStatement(query)){
			statement.setString(1, hashedToken);
			statement.setTimestamp(2, expiry);
			statement.setLong(3, accountId);
			
			int rowsUpdated = statement.executeUpdate();
			
			if (rowsUpdated > 0) {
	            return token;
	        }

	        throw new RuntimeException("Account not found.");
			
		}catch(SQLException e) {
		    throw new RuntimeException("Database error: " + e.getMessage());
		}
	}

	@Override
	public void clearRememberToken(Long accountId) {

	    String query = "UPDATE HR.ACCOUNT SET REMEMBER_TOKEN_HASH = NULL, TOKEN_EXPIRY = NULL WHERE USERID = ?";

	    try (Connection connection = dataSource.getConnection();
	         PreparedStatement statement = connection.prepareStatement(query)) {

	        statement.setLong(1, accountId);

	        statement.executeUpdate();

	    } catch (SQLException e) {
	        throw new RuntimeException("Failed to clear remember token.", e);
	    }
	}

	@Override
	public boolean validateRememberToken(Long accountId, String token) throws SQLException {
		String query = "SELECT REMEMBER_TOKEN_HASH, TOKEN_EXPIRY FROM HR.ACCOUNT WHERE USERID = ?";
		
		try (Connection connection = dataSource.getConnection();
		         PreparedStatement statement = connection.prepareStatement(query)){
			statement.setLong(1, accountId);

			try(ResultSet resultSet = statement.executeQuery()){
				if(resultSet.next()) {
					String hashedToken = resultSet.getString("REMEMBER_TOKEN_HASH");
					Timestamp expiry = resultSet.getTimestamp("TOKEN_EXPIRY");
					
					// check if token data is exists
					if(hashedToken == null || expiry == null) {
						return false;
					}
					
					// check if token is expired
					if(!expiry.after(Timestamp.from(Instant.now()))) {
						return false;
					}
					
					// check if token is right
					return BCrypt.checkpw(token, hashedToken);
				}
			}catch (SQLException e) {
		        throw new RuntimeException("Failed to validate token.", e);
		    }
			
		}
		return false;
	}

	@Override
	public Account getAccountById(Long accountId) {
		
		String query = "SELECT * FROM HR.ACCOUNT WHERE USERID = ?";
		try(Connection connection = dataSource.getConnection();
			PreparedStatement statement = connection.prepareStatement(query)){
			
			statement.setLong(1,accountId);
			try(ResultSet resultSet = statement.executeQuery()){
				if(resultSet.next()) {
					String userName = resultSet.getString("USERNAME");
					String email = resultSet.getString("EMAIL");
					Long id = resultSet.getLong("USERID");
					return new Account(id,userName,email,null);
				}
			}
		}catch (SQLException e) {
	        throw new RuntimeException("Failed to retrieve account.", e);
	    }
		return null;
		
	}

}
