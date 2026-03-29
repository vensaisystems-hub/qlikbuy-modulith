package com.qlikbuy.users.service;

import org.springframework.stereotype.Service;

import com.qlikbuy.users.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public String getUser(String user) {
		
		return userRepository.getUser(user);
	}

}
