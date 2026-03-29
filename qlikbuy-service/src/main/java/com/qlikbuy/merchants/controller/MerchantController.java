package com.qlikbuy.merchants.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qlikbuy.merchants.service.MerchantService;
import com.qlikbuy.merchants.dto.ApiResponse;
import com.qlikbuy.merchants.dto.MerchantDTO;


@RestController
@RequestMapping("/api/v1/merch")
public class MerchantController {
	
	private final MerchantService merchantService;
	
	public MerchantController(MerchantService merchantService) {
		this.merchantService = merchantService;
	}
	
	@GetMapping("/merchant")
	public String getMerchant() {
		return merchantService.getMerchant("Super Merchant");
	}
	
	  @PostMapping("/create")
	    public ResponseEntity<ApiResponse<MerchantDTO>> createMerchant(@RequestBody MerchantDTO merchantDTO) {
	        MerchantDTO createdMerchant = merchantService.createMerchant(merchantDTO);
	        
	        ApiResponse<MerchantDTO> response = new ApiResponse<>(true,"Merchant created successfully", createdMerchant,HttpStatus.CREATED.value());
	        
	        return ResponseEntity.status(HttpStatus.CREATED).body(response);
	    }
	    
	    @GetMapping("/getMerchantById/{id}")
	    public ResponseEntity<ApiResponse<MerchantDTO>> getMerchantById(@PathVariable Long id) {
	        MerchantDTO merchant = merchantService.getMerchantById(id);
	        ApiResponse<MerchantDTO> response = new ApiResponse<>(
	            true,
	            "Merchant retrieved successfully",
	            merchant,
	            HttpStatus.OK.value()
	        );
	        return ResponseEntity.ok(response);
	    }
	    
	    @GetMapping("/findMarchangeByemail/{email}")
	    public ResponseEntity<ApiResponse<MerchantDTO>> getMerchantByEmail(@PathVariable String email) {
	        MerchantDTO merchant = merchantService.getMerchantByEmail(email);
	        ApiResponse<MerchantDTO> response = new ApiResponse<>(
	            true,
	            "Merchant retrieved successfully",
	            merchant,
	            HttpStatus.OK.value()
	        );
	        return ResponseEntity.ok(response);
	    }
	    
	    @GetMapping("/getAllMerchants")
	    public ResponseEntity<ApiResponse<List<MerchantDTO>>> getAllMerchants() {
	        List<MerchantDTO> merchants = merchantService.getAllMerchants();
	        ApiResponse<List<MerchantDTO>> response = new ApiResponse<>(
	            true,
	            "Merchants retrieved successfully",
	            merchants,
	            HttpStatus.OK.value()
	        );
	        return ResponseEntity.ok(response);
	    }
	    
	    @PutMapping("/updateMerchant/{id}")
	    public ResponseEntity<ApiResponse<MerchantDTO>> updateMerchant(
	            @PathVariable Long id,
	            @RequestBody MerchantDTO merchantDTO) {
	        MerchantDTO updatedMerchant = merchantService.updateMerchant(id, merchantDTO);
	        ApiResponse<MerchantDTO> response = new ApiResponse<>(
	            true,
	            "Merchant updated successfully",
	            updatedMerchant,
	            HttpStatus.OK.value()
	        );
	        return ResponseEntity.ok(response);
	    }
	    
	    @DeleteMapping("/deleteMerchant/{id}")
	    public ResponseEntity<ApiResponse<String>> deleteMerchant(@PathVariable Long id) {
	        merchantService.deleteMerchant(id);
	        
	        ApiResponse<String> response = new ApiResponse<>(
				true,
				"Merchant deleted successfully",
				"",
				HttpStatus.OK.value()
			);
	        
	        return ResponseEntity.ok(response);
	    }
	
	

}
