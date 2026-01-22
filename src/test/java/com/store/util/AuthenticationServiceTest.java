package com.store.util;

import org.junit.Test;
import static org.junit.Assert.*;

public class AuthenticationServiceTest {

    private final AuthenticationService authService = AuthenticationService.getInstance();

    // ==========================================
    // Boundary Value Testing (BVT)
    // Boundary: Minimum length is 8
    // ==========================================

    @Test(expected = InvalidCredentialsException.class)
    public void testPasswordLengthBoundary_7Chars() throws InvalidCredentialsException {
        // Length 7: Just below boundary
        authService.validatePassword("Pass12!");
    }

    @Test
    public void testPasswordLengthBoundary_8Chars() throws InvalidCredentialsException {
        // Length 8: On boundary (Valid)
        authService.validatePassword("Pass123!");
    }

    @Test
    public void testPasswordLengthBoundary_9Chars() throws InvalidCredentialsException {
        // Length 9: Just above boundary (Valid)
        authService.validatePassword("Pass1234!");
    }

    // ==========================================
    // Equivalence Class Testing (ECT)
    // Class 1: Valid Passwords
    // Class 2: Invalid (Null)
    // Class 3: Invalid (Too Short) - Covered by BVT
    // Class 4: Invalid (Missing Uppercase)
    // Class 5: Invalid (Missing Lowercase)
    // Class 6: Invalid (Missing Digit)
    // Class 7: Invalid (Missing Special Char)
    // ==========================================

    @Test
    public void testValidPassword() throws InvalidCredentialsException {
        // Valid: Contains Upper, Lower, Digit, Special, Length >= 8
        authService.validatePassword("StrongP@ss1");
    }

    @Test(expected = InvalidCredentialsException.class)
    public void testInvalid_Null() throws InvalidCredentialsException {
        authService.validatePassword(null);
    }

    @Test
    public void testInvalid_MissingUppercase() {
        try {
            authService.validatePassword("weakp@ss1");
            fail("Expected InvalidCredentialsException for missing uppercase");
        } catch (InvalidCredentialsException e) {
            assertEquals("Password must contain at least one uppercase letter", e.getMessage());
        }
    }

    @Test
    public void testInvalid_MissingLowercase() {
        try {
            authService.validatePassword("WEAKP@SS1");
            fail("Expected InvalidCredentialsException for missing lowercase");
        } catch (InvalidCredentialsException e) {
            assertEquals("Password must contain at least one lowercase letter", e.getMessage());
        }
    }

    @Test
    public void testInvalid_MissingDigit() {
        try {
            authService.validatePassword("WeakPass!");
            fail("Expected InvalidCredentialsException for missing digit");
        } catch (InvalidCredentialsException e) {
            assertEquals("Password must contain at least one number", e.getMessage());
        }
    }

    @Test
    public void testInvalid_MissingSpecialChar() {
        try {
            authService.validatePassword("WeakPass1");
            fail("Expected InvalidCredentialsException for missing special character");
        } catch (InvalidCredentialsException e) {
            assertEquals("Password must contain at least one special character", e.getMessage());
        }
    }
}
