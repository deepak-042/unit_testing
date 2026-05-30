package com.deepak.testing_demo.Service;

public class MembershipDiscount {
    public int getDiscount(String tier) {
        if (tier == null) return 0;
        return switch (tier.toLowerCase().trim()) {
            case "silver" -> 10;
            case "gold" -> 20;
            case "platinum" -> 30;
            default -> 0;
        };
    }
}
