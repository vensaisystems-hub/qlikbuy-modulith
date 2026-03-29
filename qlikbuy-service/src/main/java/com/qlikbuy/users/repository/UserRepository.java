package com.qlikbuy.users.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
	
	public String getUser(String user) {
		// Code to save user to the database
		return "User " + user + " saved to the database.";
	}

}
