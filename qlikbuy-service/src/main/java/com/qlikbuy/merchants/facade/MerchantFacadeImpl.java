package com.qlikbuy.merchants.facade;

import org.springframework.stereotype.Component;

import com.qlikbuy.merchants.MerchantFacade;
import com.qlikbuy.merchants.controller.MerchantController;

@Component
public class MerchantFacadeImpl implements MerchantFacade {

	private final MerchantController merchantController;
	
	public MerchantFacadeImpl(MerchantController merchantService) {
		this.merchantController = merchantService;
	}
	
	@Override
	public String getMerchant(String name) {
		return merchantController.getMerchant();
	}

}
