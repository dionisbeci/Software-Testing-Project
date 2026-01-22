package com.store.util;

import org.junit.Test;
import static org.junit.Assert.*;

public class ValidationUtilTest {

    // ==========================================
    // Method: isValidUsername
    // BVT: Length 3-20
    // Equivalence: Valid chars vs Invalid chars
    // ==========================================

    @Test
    public void testIsValidUsername_BVT01_Len02_Fail() {
        // Boundary: 2 chars (Below Min) -> False
        assertFalse("Expected 2 chars to be invalid", ValidationUtil.isValidUsername("ab"));
    }

    @Test
    public void testIsValidUsername_BVT02_Len03_Pass() {
        // Boundary: 3 chars (Min) -> True
        assertTrue("Expected 3 chars to be valid", ValidationUtil.isValidUsername("abc"));
    }

    @Test
    public void testIsValidUsername_BVT03_Len20_Pass() {
        // Boundary: 20 chars (Max) -> True
        String username = "abcdefghijklmnopqrst";
        assertTrue("Expected 20 chars to be valid", ValidationUtil.isValidUsername(username));
    }

    @Test
    public void testIsValidUsername_BVT04_Len21_Fail() {
        // Boundary: 21 chars (Above Max) -> False
        String username = "abcdefghijklmnopqrstu";
        assertFalse("Expected 21 chars to be invalid", ValidationUtil.isValidUsername(username));
    }

    @Test
    public void testIsValidUsername_EC01_ValidPattern() {
        // Equivalence: Alphanumeric + Underscore + Hyphen
        assertTrue(ValidationUtil.isValidUsername("User_Name-123"));
    }

    @Test
    public void testIsValidUsername_EC02_InvalidChars() {
        // Equivalence: Special characters not allowed
        assertFalse(ValidationUtil.isValidUsername("User@Name"));
    }

    @Test
    public void testIsValidUsername_EC03_Null() {
        // Null check
        assertFalse(ValidationUtil.isValidUsername(null));
    }

    @Test
    public void testIsValidUsername_EC04_Empty() {
        // Empty check
        assertFalse(ValidationUtil.isValidUsername(""));
    }

    // ==========================================
    // Method: isValidPrice
    // Regex: ^\\d+(\\.\\d{1,2})?$
    // ==========================================

    @Test
    public void testIsValidPrice_EC01_Integer_Pass() {
        // Valid integer
        assertTrue(ValidationUtil.isValidPrice("100"));
    }

    @Test
    public void testIsValidPrice_EC02_Decimal_Pass() {
        // Valid decimal
        assertTrue(ValidationUtil.isValidPrice("10.99"));
    }

    @Test
    public void testIsValidPrice_EC03_Negative_Fail() {
        // Equivalence: Negative
        assertFalse(ValidationUtil.isValidPrice("-5"));
    }

    @Test
    public void testIsValidPrice_EC04_InvalidFormat_Fail() {
        // Invalid text
        assertFalse(ValidationUtil.isValidPrice("abc"));
    }

    @Test
    public void testIsValidPrice_EC05_TooManyDecimals_Fail() {
        // Regex expects {1,2} decimals -> 3 decimals should fail
        assertFalse(ValidationUtil.isValidPrice("10.999"));
    }

    @Test
    public void testIsValidPrice_EC06_Null() {
        assertFalse(ValidationUtil.isValidPrice(null));
    }

    // ==========================================
    // Extra Coverage (Statement/Branch)
    // ==========================================

    @Test
    public void testIsValidName_Pass() {
        assertTrue(ValidationUtil.isValidName("John Doe"));
    }

    @Test
    public void testIsValidName_Fail() {
        // Too short
        assertFalse(ValidationUtil.isValidName("A"));
    }

    @Test
    public void testIsValidEmail_Pass() {
        assertTrue(ValidationUtil.isValidEmail("test@example.com"));
    }

    @Test
    public void testIsValidEmail_Fail() {
        assertFalse(ValidationUtil.isValidEmail("test"));
    }

    @Test
    public void testValidateNotNull_Success() {
        ValidationUtil.validateNotNull(new Object(), "TestObj");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidateNotNull_Fail() {
        ValidationUtil.validateNotNull(null, "TestObj");
    }

    @Test
    public void testValidatePositive_Success() {
        ValidationUtil.validatePositive(10.0, "Price");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidatePositive_Fail() {
        ValidationUtil.validatePositive(0.0, "Price"); // <= 0 throws
    }
}
