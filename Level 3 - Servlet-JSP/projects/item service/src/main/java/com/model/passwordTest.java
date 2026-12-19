package com.model;

import org.mindrot.jbcrypt.BCrypt;

public class passwordTest {

	 public static void main(String[] args) {
// $2a$10$X4JBmsp.4Nakhb8RFjwQKemH.YLHTbIaV26Z4NSfR7afVLqqpo7H2
// $2a$10$qQHMuENP9MGOvYX07dK6meUE3CwwM3Csy75OdpzgFlqc3NLiBa8LO
// $2a$10$EaVUhIIM3MD6xcU8Rpjt6uokW/6h7u1KHG6VSeefKYW0zOnjKfLWG

	        // Original password
	        String password = "Aya123456";

	        // Generate Salt
	        String salt = BCrypt.gensalt();

	        // Hash the password
	        String hashedPassword = BCrypt.hashpw(password, salt);

	        System.out.println("Original Password: " + password);
	        System.out.println("Hashed Password: " + hashedPassword);

	        // Check correct password
	        boolean isCorrect = BCrypt.checkpw("Aya123456", hashedPassword);

	        System.out.println("Correct Password: " + isCorrect);

	        // Check wrong password
	        boolean isWrong = BCrypt.checkpw("Wrong123", hashedPassword);

	        System.out.println("Wrong Password: " + isWrong);
	    }
}
