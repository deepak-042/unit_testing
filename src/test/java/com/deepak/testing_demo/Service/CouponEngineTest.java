package com.deepak.testing_demo.Service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class CouponEngineTest {
    private final CouponEngine engine = new CouponEngine();
    @ParameterizedTest
    @CsvSource({
            "WELCOME10, 0.10",
            "SUPERDEAL20, 0.20",
            "MEGA30, 0.30",
            "INVALIDCODE, 0.0"
    })
    void shouldReturnCorrectDiscountForCoupons(String inputCoupon, double expectedDiscount) {
        // Act
        double actualDiscount = engine.getDiscountPercentage(inputCoupon);

        // Assert
        assertThat(actualDiscount).isEqualTo(expectedDiscount);
    }
}
