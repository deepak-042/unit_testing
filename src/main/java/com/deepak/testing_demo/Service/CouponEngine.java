package com.deepak.testing_demo.Service;

public class CouponEngine {
    public double getDiscountPercentage(String coupon) {
        if (coupon == null) return 0.0;

        return switch (coupon.toUpperCase().trim()) {
            case "WELCOME10" -> 0.10;
            case "SUPERDEAL20" -> 0.20;
            case "MEGA30" -> 0.30;
            default -> 0.0;
        };
    }
}
