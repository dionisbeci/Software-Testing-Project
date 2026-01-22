package com.store;

import com.store.model.Administrator;
import com.store.util.InvalidCredentialsException;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserTest {

    private Administrator admin;

    @Before
    public void setUp() {
        // User is abstract, so we test it via a concrete subclass (Administrator)
        admin = new Administrator("adminUser", "hashedPass123", "Admin Name", "admin@store.com", "1234567890");
        // Manually set active for testing
        admin.setActive(true);
    }

    // ==========================================
    // Login Verification
    // ==========================================

    @Test
    public void testLogin_ValidCredentials() throws InvalidCredentialsException {
        // Note: In a real unit test with hashed passwords, we'd mock the hash check or
        // set expectation
        // Assuming simplistic check for this unit test or that hash matches input for
        // test purposes
        // Since logic in User.java compares this.password.equals(password),
        // we pass the raw password if hashing isn't done inside the model's constructor
        // (it usually is in Controller).
        // Let's check User.java: this.password = password (in constructor). Controller
        // does hashing.
        // So for Unit Test of Model, we pass the "stored" password.

        boolean result = admin.login("adminUser", "hashedPass123");
        assertTrue("Login should succeed with correct credentials", result);
        assertNotNull("Last login time should be updated", admin.getLastLogin());
    }

    @Test(expected = InvalidCredentialsException.class)
    public void testLogin_InvalidPassword() throws InvalidCredentialsException {
        admin.login("adminUser", "wrongPass");
    }

    @Test(expected = InvalidCredentialsException.class)
    public void testLogin_InvalidUsername() throws InvalidCredentialsException {
        admin.login("wrongUser", "hashedPass123");
    }

    @Test(expected = InvalidCredentialsException.class)
    public void testLogin_DeactivatedAccount() throws InvalidCredentialsException {
        admin.setActive(false);
        admin.login("adminUser", "hashedPass123");
    }

    // ==========================================
    // Setter Validations
    // ==========================================

    @Test
    public void testSetEmail_Valid() {
        admin.setEmail("new@test.com");
        assertEquals("new@test.com", admin.getEmail());
    }

    @Test
    public void testSetEmail_Invalid() {
        String original = admin.getEmail();
        admin.setEmail("invalid-email-format");
        assertEquals("Email should not change for invalid input", original, admin.getEmail());
    }

    @Test
    public void testSetPhone_Valid() {
        admin.setPhone("+9876543210");
        assertEquals("+9876543210", admin.getPhone());
    }

    @Test
    public void testSetPhone_Invalid() {
        String original = admin.getPhone();
        admin.setPhone("abc"); // Invalid characters
        assertEquals("Phone should not change for invalid input", original, admin.getPhone());
    }
}
