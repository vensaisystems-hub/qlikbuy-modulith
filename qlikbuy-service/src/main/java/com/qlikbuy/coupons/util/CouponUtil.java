package com.qlikbuy.coupons.util;

import com.qlikbuy.coupons.entity.Coupon;
import com.qlikbuy.coupons.entity.enums.DiscountType;
import java.math.BigDecimal;
import java.util.UUID;

public class CouponUtil {

    public static String generateCouponCode() {
        return "CPN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public static BigDecimal calculateDiscount(Coupon coupon, BigDecimal purchaseAmount) {
        if (coupon.getDiscountType() == DiscountType.PERCENTAGE) {
            return purchaseAmount.multiply(coupon.getDiscountValue().divide(BigDecimal.valueOf(100)));
        } else if (coupon.getDiscountType() == DiscountType.FIXED_AMOUNT) {
            return coupon.getDiscountValue();
        } else if (coupon.getDiscountType() == DiscountType.FREE_SHIPPING) {
            return BigDecimal.ZERO;
        } else if (coupon.getDiscountType() == DiscountType.CASHBACK) {
            return coupon.getDiscountValue();
        }
        return BigDecimal.ZERO;
    }

    public static BigDecimal applyMaxDiscount(BigDecimal discount, BigDecimal maxDiscount) {
        if (maxDiscount != null && discount.compareTo(maxDiscount) > 0) {
            return maxDiscount;
        }
        return discount;
    }

    public static Boolean isValidMinPurchase(Coupon coupon, BigDecimal purchaseAmount) {
        if (coupon.getMinPurchaseAmount() == null) {
            return true;
        }
        return purchaseAmount.compareTo(coupon.getMinPurchaseAmount()) >= 0;
    }
}
