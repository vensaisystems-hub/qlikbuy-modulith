package com.qlikbuy.merchants.dto;

public record ApiResponse<T>(boolean success, String message, T data, long timestamp) {
	
	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(true, "Success", data, System.currentTimeMillis());
	}

	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<>(false, message, null, System.currentTimeMillis());
	}

}

