package com.deepak.testing_demo.Service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PasswordValidatorTest {
    private final PasswordValidator password = new PasswordValidator();
    @Test
    void shouldThrowExceptionWhenPasswordIsTooShort(){
        assertThatThrownBy(()-> password.validate("short"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Password must be at least 8 characters long");
    }
    @Test
    void shouldThrowExceptionWhenPasswordLacksDigit(){
        assertThatThrownBy(()->password.validate("abdeepak"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Password must contain at least one digit");
    }



}
