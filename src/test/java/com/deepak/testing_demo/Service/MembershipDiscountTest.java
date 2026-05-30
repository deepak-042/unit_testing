package com.deepak.testing_demo.Service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

public class MembershipDiscountTest {
    private final MembershipDiscount discount = new MembershipDiscount();
    @ParameterizedTest
    @CsvSource({
            "silver, 10",
            "gold , 20",
            "platinum,30",
            "INVALIDCODE, 0"
    })
    void shouldReturnCorrectDiscount(String inputCoupon , int expectedDiscount){
        int actualDiscount = discount.getDiscount(inputCoupon);
        assertThat(actualDiscount).isEqualTo(expectedDiscount);
    }
}
