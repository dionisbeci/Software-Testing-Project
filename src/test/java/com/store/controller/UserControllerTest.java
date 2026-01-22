package com.store.controller;

import com.store.model.User;
import com.store.util.UserRole;
import org.junit.Test;
import org.junit.After;
import org.junit.Before;

import java.io.IOException;
import java.util.Optional;
import static org.junit.Assert.*;

public class UserControllerTest {

    private UserController userController;
    private final String TEST_USER = "testAdmin";
    private final String TEST_PASS = "Pass123!";

    @Before
    public void setUp() throws IOException {
        // Get singleton instance
        userController = UserController.getInstance();

        // Cleanup potentially existing test user from previous runs
        Optional<User> existing = userController.getUserByUsername(TEST_USER);
        if (existing.isPresent()) {
            userController.deleteUser(existing.get().getId());
        }
    }

    @After
    public void tearDown() throws IOException {
        // Cleanup after test
        Optional<User> existing = userController.getUserByUsername(TEST_USER);
        if (existing.isPresent()) {
            userController.deleteUser(existing.get().getId());
        }
    }

    // ==========================================
    // Integration Tests: Controller + Model + File I/O
    // ==========================================

    @Test
    public void testCreateUser_Integration() throws IOException {
        // INT-USR-01: Create Administrator
        User newUser = userController.createUser(
                TEST_USER,
                TEST_PASS,
                "Test Administrator",
                "admin@test.com",
                "1234567890",
                UserRole.ADMINISTRATOR,
                null);

        assertNotNull("User should be created", newUser);
        assertEquals("Username should match", TEST_USER, newUser.getUsername());

        // Verify Persistence (Mock check by retrieving from controller which loaded
        // from file)
        Optional<User> retrieved = userController.getUserByUsername(TEST_USER);
        assertTrue("Should retrieve user from controller/store", retrieved.isPresent());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateUser_Duplicate() throws IOException {
        // INT-USR-02: Duplicate Username
        userController.createUser(TEST_USER, TEST_PASS, "Name1", "e1@t.com", "1234567890", UserRole.MANAGER, null);

        // Attempt duplicate
        userController.createUser(TEST_USER, "Pass2", "Name2", "e2@t.com", "0987654321", UserRole.MANAGER, null);
    }

    @Test
    public void testAuthenticateUser_Success() throws IOException {
        // INT-USR-03: Auth Success
        userController.createUser(TEST_USER, TEST_PASS, "Name", "e@t.com", "1234567890", UserRole.ADMINISTRATOR, null);

        boolean result = userController.authenticateUser(TEST_USER, TEST_PASS);
        assertTrue("Authentication should succeed", result);
    }

    @Test
    public void testAuthenticateUser_Fail() throws IOException {
        // INT-USR-04: Auth Fail
        userController.createUser(TEST_USER, TEST_PASS, "Name", "e@t.com", "1234567890", UserRole.ADMINISTRATOR, null);

        boolean result = userController.authenticateUser(TEST_USER, "WrongPass");
        assertFalse("Authentication should fail", result);
    }
}
