package com.qlikbuy.merchants.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OfferDTO {
    private Long offerId;
    private Long merchantId;
    private String productName;
    private String productLogoUrl;
    private Double actualPrice;
    private Double productPrice;
    private Double discountPrice;
    private Double percentageOfDiscount;
    private String location;
    private Double latitude;
    private Double longitude;
    private String productDescription;
    private LocalDateTime offerStartDate;
    private LocalDateTime offerEndDate;
    private String couponCode;
    private Boolean isActive;
	public Long getOfferId() {
		return offerId;
	}
	public void setOfferId(Long offerId) {
		this.offerId = offerId;
	}
	public Long getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(Long merchantId) {
		this.merchantId = merchantId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductLogoUrl() {
		return productLogoUrl;
	}
	public void setProductLogoUrl(String productLogoUrl) {
		this.productLogoUrl = productLogoUrl;
	}
	public Double getActualPrice() {
		return actualPrice;
	}
	public void setActualPrice(Double actualPrice) {
		this.actualPrice = actualPrice;
	}
	public Double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}
	public Double getDiscountPrice() {
		return discountPrice;
	}
	public void setDiscountPrice(Double discountPrice) {
		this.discountPrice = discountPrice;
	}
	public Double getPercentageOfDiscount() {
		return percentageOfDiscount;
	}
	public void setPercentageOfDiscount(Double percentageOfDiscount) {
		this.percentageOfDiscount = percentageOfDiscount;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public LocalDateTime getOfferStartDate() {
		return offerStartDate;
	}
	public void setOfferStartDate(LocalDateTime offerStartDate) {
		this.offerStartDate = offerStartDate;
	}
	public LocalDateTime getOfferEndDate() {
		return offerEndDate;
	}
	public void setOfferEndDate(LocalDateTime offerEndDate) {
		this.offerEndDate = offerEndDate;
	}
	public String getCouponCode() {
		return couponCode;
	}
	public void setCouponCode(String couponCode) {
		this.couponCode = couponCode;
	}
	public Boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	@Override
	public String toString() {
		return "OfferDTO [offerId=" + offerId + ", merchantId=" + merchantId + ", productName=" + productName
				+ ", actualPrice=" + actualPrice + ", productPrice=" + productPrice + ", discountPrice=" + discountPrice
				+ ", percentageOfDiscount=" + percentageOfDiscount + ", location=" + location + ", latitude=" + latitude + ", longitude=" + longitude + ", productDescription="
				+ productDescription + ", offerStartDate=" + offerStartDate + ", offerEndDate=" + offerEndDate
				+ ", couponCode=" + couponCode + ", isActive=" + isActive + "]";
	}
    
    
    
}
