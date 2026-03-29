package com.qlikbuy.users.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qlikbuy.merchants.MerchantFacade;
import com.qlikbuy.users.service.UserService;

@RestController
public class UserController {
	
	private final UserService userService;
	
	private final MerchantFacade merchantFacade;
	
	public UserController(UserService userService, MerchantFacade merchantFacade) {
		this.userService = userService;
		this.merchantFacade = merchantFacade;
	}
	
	@GetMapping("/user")
	public String getUser() {
		return userService.getUser("John Doe") + " - " + merchantFacade.getMerchant("Amazon");
	}

}
